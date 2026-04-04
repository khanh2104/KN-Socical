package com.kani.kn_social.service;

import com.kani.kn_social.dto.CommentDto;
import com.kani.kn_social.entity.Comment;
import com.kani.kn_social.entity.Post;
import com.kani.kn_social.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UserService userService;

    public CommentDto createComment(Comment comment) {
        Comment savedComment = commentRepository.save(comment);
        return convertToDto(savedComment);
    }

    public List<CommentDto> getCommentsByPost(Long postId) {
        Post post = new Post();
        post.setId(postId);
        return commentRepository.findByPostOrderByCreatedAtAsc(post).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public void deleteComment(Long id) {
        commentRepository.deleteById(id);
    }

    private CommentDto convertToDto(Comment comment) {
        CommentDto dto = new CommentDto();
        dto.setId(comment.getId());
        dto.setContent(comment.getContent());
        dto.setUser(userService.convertToDto(comment.getUser()));
        dto.setCreatedAt(comment.getCreatedAt());
        return dto;
    }
}