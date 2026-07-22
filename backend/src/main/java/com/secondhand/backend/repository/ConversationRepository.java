package com.secondhand.backend.repository;

import com.secondhand.backend.entity.Conversation;
import com.secondhand.backend.entity.Product;
import com.secondhand.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {

    Optional<Conversation> findByOtherUserAndCurrentUserAndProduct(User otherUser, User currentUser, Product product);

    List<Conversation> findByOtherUserOrCurrentUser(User otherUser, User currentUser);

}
