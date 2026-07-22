package com.secondhand.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Conversation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long chatId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "otherUser", nullable = false)
    private User otherUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "currentUser", nullable = false)
    private User currentUser;

    @OneToMany(mappedBy = "conversation")
    private List<Message> messages;

    private LocalDateTime createdAt= LocalDateTime.now();

    private LocalDateTime lastMessageAt;
}