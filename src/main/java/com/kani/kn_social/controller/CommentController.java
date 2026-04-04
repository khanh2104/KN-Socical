package com.kani.kn_social.controller;

import com.kani.kn_social.dto.CommentDto;
import com.kani.kn_social.entity.Comment;
import com.kani.kn_social.entity.Post;
import com.kani.kn_social.entity.User;
import com.kani.kn_social.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping
    public ResponseEntity<CommentDto> createComment(@RequestBody Comment comment, @RequestParam Long userId, @RequestParam Long postId) {
        User user = new User();
        user.setId(userId);
        Post post = new Post();
        post.setId(postId);
        comment.setUser(user);
        comment.setPost(post);
        CommentDto createdComment = commentService.createComment(comment);
        return ResponseEntity.ok(createdComment);
    }

    @GetMapping("/post/{postId}")
    public ResponseEntity<List<CommentDto>> getCommentsByPost(@PathVariable Long postId) {
        List<CommentDto> comments = commentService.getCommentsByPost(postId);
        return ResponseEntity.ok(comments);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }
}