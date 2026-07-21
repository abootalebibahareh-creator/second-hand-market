package com.secondhand.backend.service.impl;

import com.secondhand.backend.dto.response.ConversationResponse;
import com.secondhand.backend.dto.response.MessageResponse;
import com.secondhand.backend.dto.request.SendMessageRequest;
import com.secondhand.backend.entity.Conversation;
import com.secondhand.backend.entity.Message;
import com.secondhand.backend.entity.Product;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.exception.ConversationNotFoundException;
import com.secondhand.backend.exception.ProductNotFoundException;
import com.secondhand.backend.exception.UnauthorizedChatAccessException;
import com.secondhand.backend.exception.UserAlreadyBlockedException;
import com.secondhand.backend.repository.ConversationRepository;
import com.secondhand.backend.repository.MessageRepository;
import com.secondhand.backend.repository.ProductRepository;
import com.secondhand.backend.repository.UserRepository;
import com.secondhand.backend.service.ChatService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ChatServiceImpl implements ChatService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;

    //constructor
    public ChatServiceImpl(UserRepository userRepository , ProductRepository productRepository ,MessageRepository messageRepository ,ConversationRepository conversationRepository){
        this.userRepository = userRepository;
        this.conversationRepository = conversationRepository;
        this.messageRepository = messageRepository;
        this.productRepository = productRepository;
    }


    @Override
    public MessageResponse sendMessage(Long productId, String username, SendMessageRequest request) {

        Optional<User> optionalUser = userRepository.findByUsername(username);

        if(optionalUser.isEmpty()){
            throw new  UsernameNotFoundException("Username not found");
        }

        User buyer = optionalUser.get();

        Optional<Product> optionalProduct = productRepository.findById(productId);

        if(optionalProduct.isEmpty()){
            throw new ProductNotFoundException("Product not found");
        }

        Product product = optionalProduct.get();

        User seller = product.getOwner();

        if(buyer.getId().equals(seller.getId())){
            throw new UnauthorizedChatAccessException("You cannot start a conversation for your own product");
        }

        if(!buyer.isEnabled()){
            throw new UserAlreadyBlockedException("Buyer is blocked");
        }

        if (!seller.isEnabled()){
            throw new UserAlreadyBlockedException("You are blocked");
        }

        Optional<Conversation> optionalConversation = conversationRepository.findByBuyerAndSellerAndProduct(buyer ,seller ,product);

        Conversation conversation;
        if(optionalConversation.isPresent()){
            conversation = optionalConversation.get();
        }else {
            conversation = new Conversation();
            conversation.setBuyer(buyer);
            conversation.setSeller(seller);
            conversation.setProduct(product);
            conversation.setCreatedAt(LocalDateTime.now());

            conversation = conversationRepository.save(conversation);

        }

        Message message = new Message();
        message.setConversation(conversation);
        message.setSender(buyer);
        message.setContent(request.getContent());
        message.setSentAt(LocalDateTime.now());

        Message savedMessage = messageRepository.save(message);

        conversation.setLastMessageAt(savedMessage.getSentAt());
        conversationRepository.save(conversation);

        MessageResponse response = new MessageResponse();

        response.setId(savedMessage.getId());
        response.setSenderId(savedMessage.getSender().getId());
        response.setSenderName(savedMessage.getSender().getName());
        response.setContent(savedMessage.getContent());
        response.setSentAt(savedMessage.getSentAt());

        return response;
    }

    @Override
    public List<ConversationResponse> getUserConversations(String username) {


        Optional<User> optionalUser = userRepository.findByUsername(username);
        if(optionalUser.isEmpty()){
            throw new UsernameNotFoundException("Username not found");
        }

        User user = optionalUser.get();

        List<Conversation> conversations = conversationRepository.findByBuyerOrSeller(user ,user);

        List<ConversationResponse> conversationResponses = new ArrayList<>();

        for (Conversation conversation :conversations){

            User otherUser;

            if(conversation.getBuyer().getId().equals(user.getId())){
                otherUser = conversation.getSeller();
            }else {
                otherUser = conversation.getBuyer();
            }

            List<Message> messages = messageRepository.findByConversationOrderBySentAtAsc(conversation);

            String lastMessage = null;
            if(!messages.isEmpty()){
                lastMessage = messages.get(messages.size() -1).getContent();
            }

            ConversationResponse response =new ConversationResponse();

            response.setId(conversation.getId());

            response.setProductId(conversation.getProduct().getId());
            response.setProductTitle(conversation.getProduct().getTitle());
            response.setOtherUserId(otherUser.getId());
            response.setOtherUserName(otherUser.getName());
            response.setLastMessage(lastMessage);
            response.setLastMessageAt(conversation.getLastMessageAt());


            conversationResponses.add(response);

        }
        return conversationResponses;
    }

    @Override
    public List<MessageResponse> getConversationMessages(Long conversationId, String username) {

        Optional<User> optionalUser = userRepository.findByUsername(username);

        if(optionalUser.isEmpty()){
            throw new UsernameNotFoundException("Username not found");
        }

        User currentUser = optionalUser.get();

        Optional<Conversation> optionalConversation = conversationRepository.findById(conversationId);

        if (optionalConversation.isEmpty()){
            throw new ConversationNotFoundException("Conversation not found exception");
        }

        Conversation conversation = optionalConversation.get();

        boolean isBuyer = conversation.getBuyer().getId().equals(currentUser.getId());
        boolean isSeller = conversation.getSeller().getId().equals(currentUser.getId());

        if (!isBuyer && !isSeller) {
            throw new UnauthorizedChatAccessException("You do not have access to this conversation");
        }

        List<Message> messages = messageRepository.findByConversationOrderBySentAtAsc(conversation);

        List<MessageResponse> responses = new ArrayList<>();

        for(Message message :messages){
            MessageResponse messageResponse = new MessageResponse();

            messageResponse.setId(message.getId());
            messageResponse.setSenderId(message.getSender().getId());
            messageResponse.setSenderName(message.getSender().getName());
            messageResponse.setContent(message.getContent());
            messageResponse.setSentAt(message.getSentAt());

            responses.add(messageResponse);
        }

        return responses;
    }

    @Override
    public MessageResponse sendMessageToConversation(Long conversationId, String username, SendMessageRequest request) {

        Optional<User> optionalUser = userRepository.findByUsername(username);

        if(optionalUser.isEmpty()){
            throw new UsernameNotFoundException("Username not found");
        }

        User currentUser = optionalUser.get();

        Optional<Conversation> optionalConversation = conversationRepository.findById(conversationId);

        if (optionalConversation.isEmpty()) {
            throw new ConversationNotFoundException("Conversation not found");
        }

        Conversation conversation = optionalConversation.get();

        boolean isBuyer = conversation.getBuyer().getId().equals(currentUser.getId());
        boolean isSeller = conversation.getSeller().getId().equals(currentUser.getId());

        if (!isBuyer && !isSeller) {
            throw new UnauthorizedChatAccessException("You do not have access to this conversation");
        }

        User otherUser;
        if (isBuyer) {
            otherUser = conversation.getSeller();
        } else {
            otherUser = conversation.getBuyer();
        }

        if (!currentUser.isEnabled()) {
            throw new UserAlreadyBlockedException("You are blocked");
        }

        if (!otherUser.isEnabled()) {
            throw new UserAlreadyBlockedException("The other user is blocked");
        }

        Message message = new Message();
        message.setConversation(conversation);
        message.setSender(currentUser);
        message.setContent(request.getContent());
        message.setSentAt(LocalDateTime.now());
        Message savedMessage = messageRepository.save(message);
        conversation.setLastMessageAt(savedMessage.getSentAt());

        conversationRepository.save(conversation);


        MessageResponse response = new MessageResponse();
        response.setId(savedMessage.getId());
        response.setSenderId(savedMessage.getSender().getId());
        response.setSenderName(savedMessage.getSender().getName());
        response.setContent(savedMessage.getContent());
        response.setSentAt(savedMessage.getSentAt());

        return response;

    }
}
