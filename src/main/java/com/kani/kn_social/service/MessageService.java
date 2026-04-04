package com.kani.kn_social.service;

import com.kani.kn_social.entity.Message;
import com.kani.kn_social.entity.User;
import com.kani.kn_social.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;

    public Message sendMessage(Message message) {
        return messageRepository.save(message);
    }

    public List<Message> getConversation(User user1, User user2) {
        List<Message> messages = messageRepository.findBySenderAndReceiverOrderBySentAtAsc(user1, user2);
        messages.addAll(messageRepository.findByReceiverAndSenderOrderBySentAtAsc(user1, user2));
        messages.sort((m1, m2) -> m1.getSentAt().compareTo(m2.getSentAt()));
        return messages;
    }
}