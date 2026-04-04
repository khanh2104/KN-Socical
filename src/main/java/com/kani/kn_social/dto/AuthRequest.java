package com.kani.kn_social.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}