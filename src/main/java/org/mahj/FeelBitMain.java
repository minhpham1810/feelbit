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

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/MainInterface.fxml"));
            Parent root = fxmlLoader.load();
            this.controller = fxmlLoader.getController();
            this.controller.initEventHandlers();
            Scene scene = new Scene(root);
            primaryStage.setTitle("FeelBit");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
