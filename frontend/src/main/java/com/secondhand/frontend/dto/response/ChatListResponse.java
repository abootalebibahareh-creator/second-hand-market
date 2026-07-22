package com.secondhand.frontend.dto.response;

public class ChatListResponse {
    private Long conversationId;
    private String productTitle;
    private Long otherUserId;
    private String otherUserName;
    private String lastMessagePreview;
    private String lastMessageTime;

    public Long getConversationId() {
        return conversationId;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public Long getOtherUserId() {
        return otherUserId;
    }

    public String getOtherUserName() {
        return otherUserName;
    }

    public String getLastMessagePreview() {
        return lastMessagePreview;
    }

    public String getLastMessageTime() {
        return lastMessageTime;
    }
}
