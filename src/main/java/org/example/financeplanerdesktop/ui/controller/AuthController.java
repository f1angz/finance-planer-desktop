package org.example.financeplanerdesktop.ui.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import org.example.financeplanerdesktop.app.Navigator;

public class AuthController {

    @FXML
    private StackPane authContent;

    private final Navigator navigator;

    public AuthController(Navigator navigator) {
        this.navigator = navigator;
    }

    @FXML
    public void initialize() {
        navigator.setContentHost(authContent);
        navigator.show("login");
    }
}
