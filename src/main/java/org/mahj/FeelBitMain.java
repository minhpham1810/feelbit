package org.mahj;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class FeelBitMain extends Application {

    private MainInterfaceController mainInterfaceController;

    private JournalHistoryController journalHistoryController;

    private LogEmotionController logEmotionController;

    private MoodSuggestionHubController moodSuggestionHubController;

    private MainInterfaceController controller;

    private CreateAccountController createAcc;

    private LoginController loginController;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        // Login or create an account for first time users
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Login.fxml"));
            Parent root = fxmlLoader.load();
            this.loginController = fxmlLoader.getController();
            this.loginController.initEventHandlers();
            Scene scene = new Scene(root);
            primaryStage.setTitle("FeelBit");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
