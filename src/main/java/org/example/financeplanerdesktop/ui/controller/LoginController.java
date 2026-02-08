package org.example.financeplanerdesktop.ui.controller;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Objects;

public class LoginController {
    @FXML
    private ImageView logo;

    @FXML
    private void initialize() {
        Image image = new Image(
                Objects.requireNonNull(
                        getClass().getResourceAsStream("/icons/app-icon.png")
                )
        );
        logo.setImage(image);
    }
}
