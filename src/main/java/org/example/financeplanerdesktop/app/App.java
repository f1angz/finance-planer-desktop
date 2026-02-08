package org.example.financeplanerdesktop.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        loadFonts();
        AppContext ctx = new AppContext();

        boolean authorized = false; // пока заглушка

        String rootView = authorized
                ? "/ui/view/main-view.fxml"
                : "/ui/view/auth-view.fxml";

        FXMLLoader loader = new FXMLLoader(
                App.class.getResource(rootView)
        );
        loader.setControllerFactory(ctx::createController);

        Parent root = loader.load();

        Scene scene = new Scene(root, 1280, 720);
        scene.getStylesheets().add(App.class.getResource("/ui/styles/auth.css").toExternalForm());

        stage.setTitle("Finance Tracker");
        stage.setMinWidth(1100);
        stage.setMinHeight(650);
        stage.setScene(scene);
        stage.show();

        // стартовый экран
        ctx.navigator().show("login");
    }

    public static void main(String[] args) {
        launch(args);
    }

    private void loadFonts() {
        Font.loadFont(getClass().getResourceAsStream("/ui/fonts/Arimo-Regular.ttf"), 12);
        Font.loadFont(getClass().getResourceAsStream("/ui/fonts/Arimo-Medium.ttf"), 12);
        Font.loadFont(getClass().getResourceAsStream("/ui/fonts/Arimo-SemiBold.ttf"), 12);
        Font.loadFont(getClass().getResourceAsStream("/ui/fonts/Arimo-Bold.ttf"), 12);

        Font.loadFont(getClass().getResourceAsStream("/ui/fonts/Arimo-Italic.ttf"), 12);
        Font.loadFont(getClass().getResourceAsStream("/ui/fonts/Arimo-MediumItalic.ttf"), 12);
        Font.loadFont(getClass().getResourceAsStream("/ui/fonts/Arimo-SemiBoldItalic.ttf"), 12);
        Font.loadFont(getClass().getResourceAsStream("/ui/fonts/Arimo-BoldItalic.ttf"), 12);
    }
}
