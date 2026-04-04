package com.kani.kn_social.dto;

import lombok.Data;
import java.time.LocalDateTime;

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
}