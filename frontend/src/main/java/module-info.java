module com.secondhand.frontend {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.google.gson; requires static lombok;

    opens com.secondhand.frontend to javafx.fxml;
    exports com.secondhand.frontend;

    opens com.secondhand.frontend.controller to javafx.fxml;
    exports com.secondhand.frontend.controller;

    exports com.secondhand.frontend.enums;
    opens com.secondhand.frontend.enums to com.google.gson;


    opens com.secondhand.frontend.dto to com.google.gson;
    opens com.secondhand.frontend.dto.request to com.google.gson;
    opens com.secondhand.frontend.dto.response to com.google.gson;

    opens com.secondhand.frontend.userRole to com.google.gson;
    exports com.secondhand.frontend.controller.list;
    opens com.secondhand.frontend.controller.list to javafx.fxml;
}