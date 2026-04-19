package com.kani.kn_social.dto;

import lombok.Data;
import java.time.LocalDateTime;

import com.kani.kn_social.entity.User;

@Data
public class UserDto {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String profilePicture;
    private String coverPicture;
    private String bio;
    private LocalDateTime dateOfBirth;
    private String gender;
    private String location;
    private LocalDateTime createdAt;

    public static UserDto from(User user) {

        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setProfilePicture(user.getProfilePicture());
        dto.setCoverPicture(user.getCoverPicture());
        dto.setBio(user.getBio());
        dto.setDateOfBirth(user.getDateOfBirth());
        dto.setGender(user.getGender());
        dto.setLocation(user.getLocation());
        dto.setCreatedAt(user.getCreatedAt());

        return dto;
    }
}