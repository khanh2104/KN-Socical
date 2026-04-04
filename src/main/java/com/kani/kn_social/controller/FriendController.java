package com.kani.kn_social.controller;

import com.kani.kn_social.entity.FriendRequest;
import com.kani.kn_social.entity.User;
import com.kani.kn_social.service.FriendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/friends")
public class FriendController {

    @Autowired
    private FriendService friendService;

    @PostMapping("/request")
    public ResponseEntity<FriendRequest> sendRequest(@RequestParam Long senderId, @RequestParam Long receiverId) {
        User sender = new User();
        sender.setId(senderId);
        User receiver = new User();
        receiver.setId(receiverId);
        FriendRequest request = friendService.sendFriendRequest(sender, receiver);
        return ResponseEntity.ok(request);
    }

    @PostMapping("/accept/{requestId}")
    public ResponseEntity<FriendRequest> acceptRequest(@PathVariable Long requestId) {
        FriendRequest request = friendService.acceptFriendRequest(requestId);
        if (request != null) {
            return ResponseEntity.ok(request);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/decline/{requestId}")
    public ResponseEntity<Void> declineRequest(@PathVariable Long requestId) {
        friendService.declineFriendRequest(requestId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/pending/{userId}")
    public ResponseEntity<List<FriendRequest>> getPendingRequests(@PathVariable Long userId) {
        User user = new User();
        user.setId(userId);
        List<FriendRequest> requests = friendService.getPendingRequests(user);
        return ResponseEntity.ok(requests);
    }
}