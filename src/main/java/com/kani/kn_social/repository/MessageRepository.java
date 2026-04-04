package com.kani.kn_social.repository;

import com.kani.kn_social.entity.Message;
import com.kani.kn_social.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findBySenderAndReceiverOrderBySentAtAsc(User sender, User receiver);
    List<Message> findByReceiverAndSenderOrderBySentAtAsc(User receiver, User sender);
}