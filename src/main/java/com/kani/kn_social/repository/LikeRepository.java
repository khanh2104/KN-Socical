package com.kani.kn_social.repository;

import com.kani.kn_social.entity.Like;
import com.kani.kn_social.entity.Post;
import com.kani.kn_social.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LikeRepository extends JpaRepository<Like, Long> {
    Optional<Like> findByUserAndPost(User user, Post post);
    long countByPost(Post post);
}