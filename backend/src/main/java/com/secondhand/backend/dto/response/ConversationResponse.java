package com.secondhand.backend.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ConversationResponse {

    private Long id;
    private Long productId;
    private String productTitle;
    private Long otherUserId;//طرف مقابل پیام
    private String otherUserName;
    private String lastMessage;
    private LocalDateTime lastMessageAt;


    //constructor
    public ConversationResponse() {
    }

    public ConversationResponse(Long id, Long productId, String productTitle, Long otherUserId, String otherUserName, String lastMessage, LocalDateTime lastMessageAt) {
        this.id = id;
        this.productId = productId;
        this.productTitle = productTitle;
        this.otherUserId = otherUserId;
        this.otherUserName = otherUserName;
        this.lastMessage = lastMessage;
        this.lastMessageAt = lastMessageAt;
    }


}
