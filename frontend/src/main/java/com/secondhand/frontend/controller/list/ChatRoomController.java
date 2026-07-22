package com.secondhand.frontend.controller.list;

import com.secondhand.frontend.dto.response.ChatListResponse;
import com.secondhand.frontend.dto.response.ConversationResponse;
import com.secondhand.frontend.dto.response.MessageResponse;
import com.secondhand.frontend.service.ChatService;
import com.secondhand.frontend.session.SessionManager;
import com.secondhand.frontend.ui.ConversationCell;
import com.secondhand.frontend.ui.MessageBubbleCell;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class ChatRoomController {

    @FXML
    private ListView<ChatListResponse> conversationsListView;

    @FXML
    private ListView<MessageResponse> messagesListView;

    @FXML
    private VBox emptyStatePane;

    @FXML
    private BorderPane chatPane;

    @FXML
    private Label chatTitleLabel;

    @FXML
    private Label chatSubtitleLabel;

    @FXML
    private TextArea messageTextArea;

    private final ChatService chatService = new ChatService();
    private Long currentUserId;

    @FXML
    public void initialize() {
        currentUserId = SessionManager.getId();

        conversationsListView.setCellFactory(list -> new ConversationCell());
        messagesListView.setCellFactory(list -> new MessageBubbleCell(currentUserId));

        conversationsListView.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue == null) {
                showEmptyState();
            } else {
                showChatPane(newValue);
                loadConversation(newValue.getConversationId());
            }
        });

        loadConversations();
        showEmptyState();
    }

    private void loadConversations() {
        try {
            conversationsListView.setItems(
                    FXCollections.observableArrayList(chatService.getChatList())
            );
        } catch (Exception e) {
            conversationsListView.setItems(FXCollections.observableArrayList());
            e.printStackTrace();
        }
    }

    private void loadConversation(Long conversationId) {
        try {
            ConversationResponse conversation = chatService.getConversation(conversationId);

            chatTitleLabel.setText(
                    conversation.getOtherUser() != null
                            ? conversation.getOtherUser().getDisplayName()
                            : "Chat"
            );

            chatSubtitleLabel.setText(
                    conversation.getProduct() != null
                            ? conversation.getProduct().getTitle()
                            : ""
            );

            messagesListView.setItems(
                    FXCollections.observableArrayList(conversation.getMessages())
            );

            if (!messagesListView.getItems().isEmpty()) {
                messagesListView.scrollTo(messagesListView.getItems().size() - 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleSendMessage() {
        ChatListResponse selectedConversation = conversationsListView.getSelectionModel().getSelectedItem();
        if (selectedConversation == null) {
            return;
        }

        String content = messageTextArea.getText();
        if (content == null || content.isBlank()) {
            return;
        }

        try {
            MessageResponse sentMessage = chatService.sendMessage(
                    selectedConversation.getConversationId(),
                    content.trim()
            );

            messagesListView.getItems().add(sentMessage);
            messageTextArea.clear();
            messagesListView.scrollTo(messagesListView.getItems().size() - 1);

            loadConversations(); // refresh preview/last message time
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showEmptyState() {
        emptyStatePane.setVisible(true);
        emptyStatePane.setManaged(true);

        chatPane.setVisible(false);
        chatPane.setManaged(false);
    }

    private void showChatPane(ChatListResponse item) {
        emptyStatePane.setVisible(false);
        emptyStatePane.setManaged(false);

        chatPane.setVisible(true);
        chatPane.setManaged(true);

        chatTitleLabel.setText(item.getOtherUserName() != null ? item.getOtherUserName() : "Chat");
        chatSubtitleLabel.setText(item.getProductTitle() != null ? item.getProductTitle() : "");
    }
    @FXML
    private void handleBackToHome(ActionEvent event) {
        navigate(event, "/com/secondhand/frontend/fxml/home.fxml");
    }

    private void navigate(ActionEvent event, String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlPath)));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1366, 750));
            stage.show();
        } catch (IOException e) {
            System.err.println("خطا در بارگذاری صفحه: " + fxmlPath);
            e.printStackTrace();
        }
    }

}
