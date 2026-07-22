package com.secondhand.backend.controller;

import com.secondhand.backend.dto.response.ConversationResponse;
import com.secondhand.backend.dto.response.MessageResponse;
import com.secondhand.backend.dto.request.SendMessageRequest;
import com.secondhand.backend.security.CustomUserDetails;
import com.secondhand.backend.service.ChatService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/chat")
public class ChatController {

    private final ChatService chatService;

    @PostMapping("s/{conversationId}/messages")
    public ResponseEntity<MessageResponse> sendMessage(Long productId, @Valid @RequestBody SendMessageRequest request, @AuthenticationPrincipal CustomUserDetails customUserDetails, @PathVariable String conversationId) {

        String currentUser = customUserDetails.getUsername();
        MessageResponse response = chatService.sendMessage(productId,currentUser, request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/conversations")
    public ResponseEntity<List<ConversationResponse>> getUserConversations(@AuthenticationPrincipal CustomUserDetails customUserDetails) {

        String username = customUserDetails.getUsername();
        List<ConversationResponse> responses = chatService.getUserConversations(username);

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/conversations/{conversationId}/messages")
    public ResponseEntity<List<MessageResponse>> getConversationMessages(@PathVariable Long conversationId, @AuthenticationPrincipal CustomUserDetails customUserDetails) {

        String username = customUserDetails.getUsername();
        List<MessageResponse> responses = chatService.getConversationMessages(conversationId, username);

        return ResponseEntity.ok(responses);
    }

    @PostMapping("/conversations/{conversationId}/messages")
    public ResponseEntity<MessageResponse> sendMessageToConversation(@PathVariable Long conversationId, @Valid @RequestBody SendMessageRequest request, @AuthenticationPrincipal CustomUserDetails customUserDetails) {

        String username = customUserDetails.getUsername();
        MessageResponse response = chatService.sendMessageToConversation(conversationId, username, request);

        return ResponseEntity.ok(response);
    }
}
