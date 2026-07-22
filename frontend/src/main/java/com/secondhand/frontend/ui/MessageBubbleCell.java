
package com.secondhand.frontend.ui;

import com.secondhand.frontend.dto.response.MessageResponse;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.time.format.DateTimeFormatter;

public class MessageBubbleCell extends ListCell<MessageResponse> {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private final Long currentUserId;

    private final HBox root = new HBox();
    private final VBox bubble = new VBox(4);
    private final Label contentLabel = new Label();
    private final Label metaLabel = new Label();

    public MessageBubbleCell(Long currentUserId) {
        this.currentUserId = currentUserId;

        root.setPadding(new Insets(6, 10, 6, 10));

        bubble.setPadding(new Insets(10, 14, 10, 14));
        bubble.setSpacing(4);
        bubble.setMaxWidth(360);

        contentLabel.setWrapText(true);
        contentLabel.getStyleClass().add("message-content");
        metaLabel.getStyleClass().add("message-meta");

        bubble.getChildren().addAll(contentLabel, metaLabel);
    }

    @Override
    protected void updateItem(MessageResponse item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || item == null) {
            setText(null);
            setGraphic(null);
            return;
        }

        contentLabel.setText(item.getContent() != null ? item.getContent() : "");
        metaLabel.setText(item.getSentAt() != null ? TIME_FORMATTER.format(item.getSentAt()) : "");

        boolean isOwn = item.getSender() != null
                && item.getSender().getId() != null
                && item.getSender().getId().equals(currentUserId);

        root.getChildren().clear();

        if (isOwn) {
            root.setAlignment(Pos.CENTER_RIGHT);
            bubble.getStyleClass().setAll("message-bubble", "message-bubble-own");
        } else {
            root.setAlignment(Pos.CENTER_LEFT);
            bubble.getStyleClass().setAll("message-bubble", "message-bubble-other");
        }

        root.getChildren().add(bubble);
        setText(null);
        setGraphic(root);
    }
}
