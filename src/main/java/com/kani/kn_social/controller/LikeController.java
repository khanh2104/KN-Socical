package com.kani.kn_social.controller;

import com.kani.kn_social.entity.Post;
import com.kani.kn_social.entity.User;
import com.kani.kn_social.service.LikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/likes")
public class LikeController {

    @Autowired
    private LikeService likeService;

    @PostMapping
    public ResponseEntity<Boolean> toggleLike(@RequestParam Long userId, @RequestParam Long postId) {
        User user = new User();
        user.setId(userId);
        Post post = new Post();
        post.setId(postId);
        boolean liked = likeService.toggleLike(user, post);
        return ResponseEntity.ok(liked);
    }
}