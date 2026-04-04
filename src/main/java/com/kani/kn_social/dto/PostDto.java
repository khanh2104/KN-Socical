package com.kani.kn_social.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PostDto {
    private Long id;
    private String content;
    private String imageUrl;
    private String videoUrl;
    private UserDto user;
    private LocalDateTime createdAt;
    private int likeCount;
    private int commentCount;
}