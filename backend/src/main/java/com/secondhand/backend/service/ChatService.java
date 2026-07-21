package com.secondhand.backend.service;

import com.secondhand.backend.dto.response.ConversationResponse;
import com.secondhand.backend.dto.response.MessageResponse;
import com.secondhand.backend.dto.request.SendMessageRequest;

import java.util.List;

public interface ChatService {

    MessageResponse sendMessage(Long productId , String username , SendMessageRequest request);

    List<ConversationResponse> getUserConversations(String username);

    List<MessageResponse> getConversationMessages(Long conversationId, String username);

    MessageResponse sendMessageToConversation(Long conversationId, String username,SendMessageRequest request);
}
