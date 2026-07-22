package com.secondhand.frontend.ui;

import com.secondhand.frontend.dto.response.ChatListResponse;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ConversationCell extends ListCell<ChatListResponse> {

    private final HBox root = new HBox(10);
    private final VBox textBox = new VBox(4);

    private final Label titleLabel = new Label();
    private final Label previewLabel = new Label();
    private final Label timeLabel = new Label();

    public ConversationCell() {
        root.getStyleClass().add("conversation-cell");
        root.setAlignment(Pos.CENTER_RIGHT);
        root.setPadding(new Insets(12));

        textBox.getStyleClass().add("conversation-text-box");
        HBox.setHgrow(textBox, Priority.ALWAYS);

        titleLabel.getStyleClass().add("conversation-title");
        previewLabel.getStyleClass().add("conversation-preview");
        timeLabel.getStyleClass().add("conversation-time");

        previewLabel.setWrapText(true);

        textBox.getChildren().addAll(titleLabel, previewLabel);
        root.getChildren().addAll(timeLabel, textBox);
    }

    @Override
    protected void updateItem(ChatListResponse item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || item == null) {
            setText(null);
            setGraphic(null);
            return;
        }

        titleLabel.setText(item.getOtherUserName() != null ? item.getOtherUserName() : "Chat");
        previewLabel.setText(item.getLastMessagePreview() != null ? item.getLastMessagePreview() : "");
        timeLabel.setText(item.getLastMessageTime() != null ? item.getLastMessageTime() : "");

        setText(null);
        setGraphic(root);
    }
}
