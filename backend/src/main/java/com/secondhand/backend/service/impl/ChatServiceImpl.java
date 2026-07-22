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
    public MessageResponse sendMessage(Long productId, String username, SendMessageRequest request) {


        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));


        User sender = product.getOwner();
        if (!sender.isEnabled()){
            throw new UserAlreadyBlockedException("sender is blocked");
        }


        User receiver = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        if(!receiver.isEnabled()){
            throw new UserAlreadyBlockedException("User is blocked");
        }

        if(receiver.getId().equals(sender.getId())){
            throw new UnauthorizedChatAccessException("You cannot start a conversation for your own product");
        }



        Conversation conversation = createConversation(receiver,sender,product);
        Message message=createMessage(conversation,receiver,request);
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
        response.setSenderId(message.getSender().getId());
        response.setChatId(message.getConversation().getChatId());
        response.setSenderName(message.getSender().getName());
        response.setContent(message.getContent());
        response.setSentAt(message.getSentAt());
        response.setReadAt(message.getReadAt());
        response.setEditedAt(message.getEditedAt());
        response.setDeletedBySenderAt(message.getDeletedBySenderAt());
        return response;
    }
    private Conversation createConversation(User receiver,User sender, Product product){
        Optional<Conversation> optionalConversation = conversationRepository.findByReceiverAndSenderAndProduct(receiver ,sender ,product);
        Conversation conversation;
        if(optionalConversation.isPresent()){
            conversation = optionalConversation.get();
        }else {
            conversation = new Conversation();
            conversation.setReceiver(receiver);
            conversation.setSender(sender);
            conversation.setProduct(product);
            conversation.setCreatedAt(LocalDateTime.now());

            conversation = conversationRepository.save(conversation);

        }
        return conversation;
    }

    /**
     * this methode takes the raw into and returns a filled message entity
     * @param conversation
     * @param receiver
     * @param request
     * @return filled message entity
     */
    private Message createMessage (Conversation conversation, User receiver,SendMessageRequest request ){
        Message message = new Message();
        message.setConversation(conversation);
        message.setSender(receiver);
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

        List<Conversation> conversations = conversationRepository.findByReceiverOrSender(user ,user);

        List<ConversationResponse> conversationResponses = new ArrayList<>();

        for (Conversation conversation :conversations){

            User otherUser;

            if(conversation.getReceiver().getId().equals(user.getId())){
                otherUser = conversation.getSender();
            }else {
                otherUser = conversation.getReceiver();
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
            response.setReceiverId(otherUser.getId());
            response.setReceiverName(otherUser.getName());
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

        boolean isReceiver = conversation.getReceiver().getId().equals(currentUser.getId());
        boolean isSender = conversation.getSender().getId().equals(currentUser.getId());

        if (!isReceiver && !isSender) {
            throw new UnauthorizedChatAccessException("You do not have access to this conversation");
        }

        List<Message> messages = messageRepository.findByConversationOrderBySentAtAsc(conversation);

        List<MessageResponse> responses = new ArrayList<>();

        for(Message message :messages){
            MessageResponse messageResponse = new MessageResponse();

            messageResponse.setMessageId(message.getId());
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

        boolean isReceiver = conversation.getReceiver().getId().equals(currentUser.getId());
        boolean isSender = conversation.getSender().getId().equals(currentUser.getId());

        if (!isReceiver && !isSender) {
            throw new UnauthorizedChatAccessException("You do not have access to this conversation");
        }

        User otherUser;
        if (isReceiver) {
            otherUser = conversation.getSender();
        } else {
            otherUser = conversation.getReceiver();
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
        response.setMessageId(savedMessage.getId());
        response.setSenderId(savedMessage.getSender().getId());
        response.setSenderName(savedMessage.getSender().getName());
        response.setContent(savedMessage.getContent());
        response.setSentAt(savedMessage.getSentAt());

        return response;

    }
}
