package com.kani.kn_social.service;

import com.kani.kn_social.entity.FriendRequest;
import com.kani.kn_social.entity.User;
import com.kani.kn_social.repository.FriendRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FriendService {

    @Autowired
    private FriendRequestRepository friendRequestRepository;

    public FriendRequest sendFriendRequest(User sender, User receiver) {
        Optional<FriendRequest> existing = friendRequestRepository.findBySenderAndReceiver(sender, receiver);
        if (existing.isPresent()) {
            return existing.get();
        }
        FriendRequest request = new FriendRequest();
        request.setSender(sender);
        request.setReceiver(receiver);
        return friendRequestRepository.save(request);
    }

    public FriendRequest acceptFriendRequest(Long requestId) {
        Optional<FriendRequest> request = friendRequestRepository.findById(requestId);
        if (request.isPresent()) {
            request.get().setStatus(FriendRequest.Status.ACCEPTED);
            return friendRequestRepository.save(request.get());
        }
        return null;
    }

    public void declineFriendRequest(Long requestId) {
        friendRequestRepository.deleteById(requestId);
    }

    public List<FriendRequest> getPendingRequests(User user) {
        return friendRequestRepository.findByReceiverAndStatus(user, FriendRequest.Status.PENDING);
    }

    public List<FriendRequest> getSentRequests(User user) {
        return friendRequestRepository.findBySenderAndStatus(user, FriendRequest.Status.PENDING);
    }
}