/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: MINH PHAM
 * Section: YOUR SECTION
 * Date: 12/5/2024
 * Time: 11:36 AM
 *
 * Project: csci205_final_project
 * Package: org.mahj
 * Class: MoodEntryController
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class LogEmotionController {
    @FXML
    private AnchorPane displayPane;

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button angryBtn;

    @FXML
    private Button blehBtn;

    @FXML
    private Button confusedBtn;

    @FXML
    private HBox emojiChoices;

    @FXML
    private Button happyBtn;

    @FXML
    private TextArea journalTextArea;

    @FXML
    private Button prayingBtn;

    @FXML
    private Button sadBtn;

    @FXML
    private Button submitBtn;

    @FXML
    private ComboBox<String> triggerChoiceBox;

    @FXML
    private Button backBtn;

    @FXML
    void initialize() {
        assert angryBtn != null : "fx:id=\"angryBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert blehBtn != null : "fx:id=\"blehBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert confusedBtn != null : "fx:id=\"confusedBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert emojiChoices != null : "fx:id=\"emojiChoices\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert happyBtn != null : "fx:id=\"happyBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert journalTextArea != null : "fx:id=\"journalTextArea\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert prayingBtn != null : "fx:id=\"prayingBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert sadBtn != null : "fx:id=\"sadBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert submitBtn != null : "fx:id=\"submitBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert triggerChoiceBox != null : "fx:id=\"triggerChoiceBox\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert displayPane != null : "fx:id=\"displayPane\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert backBtn != null : "fx:id=\"backButton\" was not injected: check your FXML file 'LogEmotion.fxml'.";


        this.triggerChoiceBox.getItems().addAll("WORK", "SCHOOL", "SOCIAL", "LOVE", "FAMILY", "CUSTOM");
        initEventHandlers();

    }


    private void navigateTo(String fxmlFile) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlFile)));
            Stage stage = (Stage) displayPane.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void initEventHandlers() {
        backBtn.setOnAction(event -> {
            navigateTo("/MainInterface.fxml");
            loadSection("/MainInterface.fxml");
        });
    }

    // Utility method to load a section into the content area
    private void loadSection(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            AnchorPane newSection = loader.load();  // Load the section FXML
            displayPane.getChildren().setAll(newSection);  // Replace the content of the StackPane
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}




