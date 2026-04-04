package com.kani.kn_social.service;

import com.kani.kn_social.entity.Like;
import com.kani.kn_social.entity.Post;
import com.kani.kn_social.entity.User;
import com.kani.kn_social.repository.LikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class LikeService {

    @Autowired
    private LikeRepository likeRepository;

    public boolean toggleLike(User user, Post post) {
        Optional<Like> existingLike = likeRepository.findByUserAndPost(user, post);
        if (existingLike.isPresent()) {
            likeRepository.delete(existingLike.get());
            return false; // unliked
        } else {
            Like like = new Like();
            like.setUser(user);
            like.setPost(post);
            likeRepository.save(like);
            return true; // liked
        }
    }

    public long getLikeCount(Post post) {
        return likeRepository.countByPost(post);
    }
}