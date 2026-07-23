package com.secondhand.frontend.ui;

import com.secondhand.frontend.dto.response.CityOptionResponse;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;

public class CityCell extends ListCell<CityOptionResponse> {

    @Override
    protected void updateItem(CityOptionResponse city, boolean empty) {
        super.updateItem(city, empty);

        if (empty || city == null) {
            setText(null);
            setGraphic(null);
            return;
        }

        Label label = new Label(city.getName());
        label.getStyleClass().add("city-cell-label");

        HBox box = new HBox(label);
        box.getStyleClass().add("city-cell");

        setText(null);
        setGraphic(box);
    }
}
