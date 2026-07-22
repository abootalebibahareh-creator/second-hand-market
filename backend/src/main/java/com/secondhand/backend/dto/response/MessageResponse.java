package com.secondhand.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MessageResponse {

    private Long messageId;
    private Long currentUserId;
    private Long chatId;
    private String currentUserName;
    private String content;
    private LocalDateTime sentAt;
    private LocalDateTime readAt;
    private LocalDateTime editedAt;
    private LocalDateTime deletedAt;


}
