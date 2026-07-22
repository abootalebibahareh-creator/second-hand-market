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
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final MessageRepository messageRepository;
    private final ConversationRepository conversationRepository;



    @Override
    public MessageResponse sendMessage(Long productId, String currentUser, SendMessageRequest request) {


        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));


        User owner = product.getOwner();
        if (!owner.isEnabled()){
            throw new UserAlreadyBlockedException("User is blocked");
        }


        User otherUser  = userRepository.findByUsername(currentUser)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        if(!otherUser.isEnabled()){
            throw new UserAlreadyBlockedException("User is blocked");
        }

        if(otherUser.getId().equals(owner.getId())){
            throw new UnauthorizedChatAccessException("You cannot start a conversation for your own product");
        }



        Conversation conversation = createConversation(otherUser,owner,product);
        Message message=createMessage(conversation,otherUser,request);
        //this line might be redundent,
        // however we are getthing the last message, we can get the tme of it too
        conversation.setLastMessageAt(message.getSentAt());
        conversationRepository.save(conversation);

        return toResponse(message);
    }

    /**
     * this methode takes the filled message entity, and wraps it into a dto
     * @param message
     * @return response DTO
     */
    private MessageResponse toResponse (Message message){
        //creating the dto
        MessageResponse response = new MessageResponse();

        response.setMessageId(message.getId());
        response.setCurrentUserId(message.getCurrentUser().getId());
        response.setChatId(message.getConversation().getChatId());
        response.setCurrentUserName(message.getCurrentUser().getName());
        response.setContent(message.getContent());
        response.setSentAt(message.getSentAt());
        response.setReadAt(message.getReadAt());
        response.setEditedAt(message.getEditedAt());
        response.setDeletedAt(message.getDeletedAt());
        return response;
    }
    private Conversation createConversation(User otherUser,User currentUser, Product product){
        Optional<Conversation> optionalConversation = conversationRepository.findByOtherUserAndCurrentUserAndProduct(otherUser ,currentUser ,product);
        Conversation conversation;
        if(optionalConversation.isPresent()){
            conversation = optionalConversation.get();
        }else {
            conversation = new Conversation();
            conversation.setOtherUser(otherUser);
            conversation.setCurrentUser(currentUser);
            conversation.setProduct(product);
            conversation.setCreatedAt(LocalDateTime.now());

            conversation = conversationRepository.save(conversation);

        }
        return conversation;
    }

    /**
     * this methode takes the raw into and returns a filled message entity
     * @param conversation
     * @param otherUser
     * @param request
     * @return filled message entity
     */
    private Message createMessage (Conversation conversation, User otherUser,SendMessageRequest request ){
        Message message = new Message();
        message.setConversation(conversation);
        message.setCurrentUser(otherUser);
        message.setContent(request.getContent());
        message.setSentAt(LocalDateTime.now());

        messageRepository.save(message);
        return message;
    }

    @Override
    public List<ConversationResponse> getUserConversations(String username) {


        Optional<User> optionalUser = userRepository.findByUsername(username);
        if(optionalUser.isEmpty()){
            throw new UsernameNotFoundException("Username not found");
        }

        User user = optionalUser.get();

        List<Conversation> conversations = conversationRepository.findByOtherUserOrCurrentUser(user ,user);

        List<ConversationResponse> conversationResponses = new ArrayList<>();

        for (Conversation conversation :conversations){

            User otherUser;

            if(conversation.getOtherUser().getId().equals(user.getId())){
                otherUser = conversation.getCurrentUser();
            }else {
                otherUser = conversation.getOtherUser();
            }

            List<Message> messages = messageRepository.findByConversationOrderBySentAtAsc(conversation);

            String lastMessage = null;
            if(!messages.isEmpty()){
                lastMessage = messages.get(messages.size() -1).getContent();
            }

            ConversationResponse response =new ConversationResponse();

            response.setChatId(conversation.getChatId());

            response.setProductId(conversation.getProduct().getId());
            response.setProductTitle(conversation.getProduct().getTitle());
            response.setOtherUserId(otherUser.getId());
            response.setOtherUsername(otherUser.getName());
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

        boolean isOtherUser = conversation.getOtherUser().getId().equals(currentUser.getId());
        boolean isCurrentUser = conversation.getCurrentUser().getId().equals(currentUser.getId());

        if (!isOtherUser && !isCurrentUser) {
            throw new UnauthorizedChatAccessException("You do not have access to this conversation");
        }

        List<Message> messages = messageRepository.findByConversationOrderBySentAtAsc(conversation);

        List<MessageResponse> responses = new ArrayList<>();

        for(Message message :messages){
            MessageResponse messageResponse = new MessageResponse();

            messageResponse.setMessageId(message.getId());
            messageResponse.setCurrentUserId(message.getCurrentUser().getId());
            messageResponse.setCurrentUserName(message.getCurrentUser().getName());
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

        boolean isOtherUser = conversation.getOtherUser().getId().equals(currentUser.getId());
        boolean isCurrentUser = conversation.getCurrentUser().getId().equals(currentUser.getId());

        if (!isOtherUser && !isCurrentUser) {
            throw new UnauthorizedChatAccessException("You do not have access to this conversation");
        }

        User otherUser;
        if (isOtherUser) {
            otherUser = conversation.getCurrentUser();
        } else {
            otherUser = conversation.getOtherUser();
        }

        if (!currentUser.isEnabled()) {
            throw new UserAlreadyBlockedException("You are blocked");
        }

        if (!otherUser.isEnabled()) {
            throw new UserAlreadyBlockedException("The other user is blocked");
        }

        Message message = new Message();
        message.setConversation(conversation);
        message.setCurrentUser(currentUser);
        message.setContent(request.getContent());
        message.setSentAt(LocalDateTime.now());
        Message savedMessage = messageRepository.save(message);
        conversation.setLastMessageAt(savedMessage.getSentAt());

        conversationRepository.save(conversation);


        MessageResponse response = new MessageResponse();
        response.setMessageId(savedMessage.getId());
        response.setCurrentUserId(savedMessage.getCurrentUser().getId());
        response.setCurrentUserName(savedMessage.getCurrentUser().getName());
        response.setContent(savedMessage.getContent());
        response.setSentAt(savedMessage.getSentAt());

        return response;

    }
}
