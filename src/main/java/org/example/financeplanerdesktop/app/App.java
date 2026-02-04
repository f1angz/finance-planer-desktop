package org.example.financeplanerdesktop.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        AppContext ctx = new AppContext();

        FXMLLoader loader = new FXMLLoader(App.class.getResource("/ui/view/main-view.fxml"));
        loader.setControllerFactory(ctx::createController);

        Parent root = loader.load();

        Scene scene = new Scene(root, 1280, 720);
        scene.getStylesheets().add(App.class.getResource("/ui/styles/app.css").toExternalForm());

        stage.setTitle("Finance Tracker");
        stage.setMinWidth(1100);
        stage.setMinHeight(650);
        stage.setScene(scene);
        stage.show();

        // стартовый экран
        ctx.navigator().show("dashboard");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
