package com.kani.kn_social.service;

import com.kani.kn_social.dto.ApiResponse;
import com.kani.kn_social.dto.AuthRequest;
import com.kani.kn_social.dto.AuthResponse;
import com.kani.kn_social.dto.RegisterRequest;
import com.kani.kn_social.dto.UserDto;
import com.kani.kn_social.entity.User;
import com.kani.kn_social.security.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final LoginAttemptService loginAttemptService;
    private final AuditService auditService;
    private final TokenService tokenService;
    private final JwtUtil jwtProvider;

    public ApiResponse<AuthResponse> login(AuthRequest request, HttpServletRequest httpRequest) {

        String email = request.getEmail();
        String ip = httpRequest.getRemoteAddr();

        // 1. Check account bị block chưa
        if (loginAttemptService.isBlocked(email, ip)) {
            throw new RuntimeException("Tài khoản bị khóa tạm thời do nhập sai nhiều lần");
        }

        // 2. Authenticate
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            email,
                            request.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);

        } catch (BadCredentialsException e) {
            loginAttemptService.loginFailed(email, ip);
            auditService.log(email, "LOGIN_FAILED", ip);
            throw new RuntimeException("Email hoặc mật khẩu không đúng");
        }

        // 3. Load user
        User user = userService.getUserEntityByEmail(email);
        if (user == null)
            throw new RuntimeException("User không tồn tại");

        // 4. Check status
        if (user.getStatus() != User.Status.ACTIVE) {
            throw new RuntimeException("Tài khoản chưa được kích hoạt");
        }

        // 5. Generate token
        String accessToken = jwtProvider.generateAccessToken(user.getEmail());
        String refreshToken = jwtProvider.generateRefreshToken(user.getEmail());

        // 6. Lưu refresh token (Redis/DB)
        tokenService.save(refreshToken, user.getEmail());

        // 7. Reset login attempt
        loginAttemptService.loginSuccess(email, ip);

        // 8. Audit log
        auditService.log(
                email,
                "LOGIN_SUCCESS",
                httpRequest.getRemoteAddr());

        // 9. Build response
        // 9. Response
        AuthResponse authResponse = AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .user(UserDto.from(user))
                .build();
        return ApiResponse.success(
                "Login success",
                authResponse,
                200);

    }

    public ApiResponse<Void> register(RegisterRequest request) {
        if (userService.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        userService.saveUser(user);
        return ApiResponse.success(
                "Register success. Please login.",
                null,
                201);
    }
}