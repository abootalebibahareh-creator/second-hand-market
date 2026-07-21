package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.AdminUserResponse;
import com.secondhand.frontend.dto.response.BlockOrUnBlockResponse;
import com.secondhand.frontend.service.AdminService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class UserCardController {

    @FXML
    private Label idLabel;
    @FXML
    private Label nameLabel;
    @FXML
    private Label usernameLabel;
    @FXML
    private Label emailLabel;
    @FXML
    private Label phoneNumberLabel;
    @FXML
    private Label statusLabel;
    @FXML
    private Button blockButton;
    @FXML
    private Label errorLabel;

    private AdminUserResponse user;

    private AdminService adminService = new AdminService();


    public void setUser(AdminUserResponse response){

        errorLabel.setVisible(false);

        this.user = response;

        idLabel.setText(String.valueOf(response.getId()));
        nameLabel.setText(response.getName());
        usernameLabel.setText(response.getUsername());
        emailLabel.setText(response.getEmail());
        phoneNumberLabel.setText(response.getPhoneNumber());

        if(response.isEnabled()){
            statusLabel.setText("Active");
            blockButton.setText("Block");
        }else {
            statusLabel.setText("Block");
            blockButton.setText("UnBlock");
        }
    }

    public void handleBlocking(){

        Long id = Long.valueOf(idLabel.getText());
        String nameButton = blockButton.getText();
        BlockOrUnBlockResponse blockOrUnBlockResponse ;

        if(nameButton.equals("Block")){
           blockOrUnBlockResponse = adminService.blocking(id);
           errorLabel.setText(blockOrUnBlockResponse.getMessage());
           errorLabel.setVisible(true);
           blockButton.setText("UnBlock");
           statusLabel.setText("Block");
           user.setEnabled(false);

        }
        if(nameButton.equals("UnBlock")){
            blockOrUnBlockResponse = adminService.unBlocking(id);
            errorLabel.setText(blockOrUnBlockResponse.getMessage());
            errorLabel.setVisible(true);
            blockButton.setText("Block");
            statusLabel.setText("Active");
            user.setEnabled(true);

        }


    }
}
