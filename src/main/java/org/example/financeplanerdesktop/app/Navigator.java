package org.example.financeplanerdesktop.app;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.util.Map;

public class Navigator {
    private StackPane contentHost;

    private final Map<String, String> routes = Map.of(
            "dashboard", "/ui/view/dashboard.fxml",
            "operations", "/ui/view/operations.fxml",
            "login", "/ui/view/login.fxml",
            "register", "/ui/view/register.fxml"
    );

    public void setContentHost(StackPane contentHost) {
        this.contentHost = contentHost;
    }

    public void show(String routeKey) {
        if (contentHost == null) {
            throw new IllegalStateException("Navigator: contentHost is not set (call setContentHost in MainController)");
        }
        String fxml = routes.get(routeKey);
        if (fxml == null) {
            throw new IllegalArgumentException("Unknown route: " + routeKey);
        }

        try {
            Node view = FXMLLoader.load(App.class.getResource(fxml));
            contentHost.getChildren().setAll(view);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load view: " + fxml, e);
        }
    }
}
