package com.kani.kn_social.service;

import com.kani.kn_social.dto.PostDto;
import com.kani.kn_social.entity.Post;
import com.kani.kn_social.entity.User;
import com.kani.kn_social.repository.PostRepository;
import com.kani.kn_social.repository.LikeRepository;
import com.kani.kn_social.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UserService userService;

    public PostDto createPost(Post post) {
        Post savedPost = postRepository.save(post);
        return convertToDto(savedPost);
    }

    public List<PostDto> getAllPosts() {
        return postRepository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<PostDto> getPostsByUser(Long userId) {
        User user = new User();
        user.setId(userId);
        return postRepository.findByUserOrderByCreatedAtDesc(user).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public PostDto getPostById(Long id) {
        return postRepository.findById(id).map(this::convertToDto).orElse(null);
    }

    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }

    private PostDto convertToDto(Post post) {
        PostDto dto = new PostDto();
        dto.setId(post.getId());
        dto.setContent(post.getContent());
        dto.setImageUrl(post.getImageUrl());
        dto.setVideoUrl(post.getVideoUrl());
        dto.setUser(userService.convertToDto(post.getUser()));
        dto.setCreatedAt(post.getCreatedAt());
        dto.setLikeCount((int) likeRepository.countByPost(post));
        dto.setCommentCount(commentRepository.findByPostOrderByCreatedAtAsc(post).size());
        return dto;
    }
}