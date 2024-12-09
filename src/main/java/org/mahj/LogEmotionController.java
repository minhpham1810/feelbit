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
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.ResourceBundle;

import com.mongodb.client.MongoCollection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import org.bson.Document;
import org.mahj.feelBitLogin.MongoDBConnect;
import org.mahj.feelBitMoodTracking.*;

/**
 * Class used to handle the logic of logging an emotion
 * in the logEmotion page.
 */
public class LogEmotionController {
    @FXML
    private AnchorPane displayPane;

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ToggleButton angryBtn;

    @FXML
    private ToggleButton blehBtn;

    @FXML
    private ToggleButton confusedBtn;

    @FXML
    private HBox emojiChoices;

    @FXML
    private ToggleButton happyBtn;

    @FXML
    private TextArea journalTextArea;

    @FXML
    private ToggleButton prayingBtn;

    @FXML
    private ToggleButton sadBtn;

    @FXML
    private Button submitBtn;

    @FXML
    private ComboBox<String> triggerChoiceBox;

    @FXML
    private Button backBtn;

    @FXML
    void initialize() {
        assert angryBtn != null : "fx:id=\"angryBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert backBtn != null : "fx:id=\"backBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert blehBtn != null : "fx:id=\"blehBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert confusedBtn != null : "fx:id=\"confusedBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert displayPane != null : "fx:id=\"displayPane\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert emojiChoices != null : "fx:id=\"emojiChoices\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert happyBtn != null : "fx:id=\"happyBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert journalTextArea != null : "fx:id=\"journalTextArea\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert prayingBtn != null : "fx:id=\"prayingBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert sadBtn != null : "fx:id=\"sadBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert submitBtn != null : "fx:id=\"submitBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert triggerChoiceBox != null : "fx:id=\"triggerChoiceBox\" was not injected: check your FXML file 'LogEmotion.fxml'.";


        this.triggerChoiceBox.getItems().addAll("<TRIGGER>  ","WORK", "SCHOOL", "SOCIAL", "LOVE", "FAMILY", "CUSTOM");

        initEventHandlers();

    }

    /** Store current user log */
    public UserLog currentLog;

    /** Store selected emoji */
    public MoodEntry emoji;

    /** Journal entry to be displayed in MoodSuggestionHub */
    public static String journalDisplay;

    /** Suggestion to be displayed in MoodSuggestionHub */
    public static String suggestionDisplay;

    /**
     * Helper function to help move from one page to another.
     *
     * @param fxmlFile - The fxml file parsed.
     */
    private void navigateTo(String fxmlFile) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlFile)));
            Stage stage = (Stage) displayPane.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieve the string representation of the journal entry
     *
     * @return -journalDisplay
     */
    public String getJournalDisplay() {
        return journalDisplay;
    }

    /**
     * Retrieve the string representation of the suggestion entry
     *
     * @return - suggestionDisplay
     */
    public String getSuggestionDisplay() {
        return suggestionDisplay;
    }

    /**
     * Implements the logic that happens when a button is clicked.
     */
    public void initEventHandlers() {

        // Back button to go back to the main interface
        this.backBtn.setOnAction(event -> {
            navigateTo("/MainInterface.fxml");
            loadSection("/MainInterface.fxml");
        });

        // Event handler for submit button
        this.submitBtn.setOnAction(event -> {

            // store journal input
            String inputText = journalTextArea.getText();
            JournalEntry journalEntry = new JournalEntry(inputText);

            // store trigger selection
            TriggerEntry trigger = storeTriggerSelection();

            // Generate suggestion
            Suggestion suggestion = new Suggestion();
            suggestion.generateSuggestion(journalEntry, trigger, this.emoji);

            // Store the current userLog to the database
            currentLog = new UserLog(LoginController.userObjectId, this.emoji, journalEntry, trigger, suggestion);
            MongoCollection<Document> userLogDatabase = MongoDBConnect.getDatabase().getCollection("userLogs");
            Document userLogDoc = convertUserLogToDocument(currentLog);
            userLogDatabase.insertOne(userLogDoc);

            // Store information to show in MoodSuggestionHub
            journalDisplay = journalEntry.toString();
            suggestionDisplay = suggestion.toString();
            System.out.println(currentLog);

            // Move to MoodSuggestionHub to view suggestion
            navigateTo("/MoodSuggestionHub.fxml");
            loadSection("/MoodSuggestionHub.fxml");
        });

        // Set up toggle group for emoji selection
        ToggleGroup group = new ToggleGroup();
        happyBtn.setToggleGroup(group);
        sadBtn.setToggleGroup(group);
        blehBtn.setToggleGroup(group);
        sadBtn.setToggleGroup(group);
        angryBtn.setToggleGroup(group);
        prayingBtn.setToggleGroup(group);

        group.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                // Get the selected emoji button
                ToggleButton selectedButton = (ToggleButton) newValue.getToggleGroup().getSelectedToggle();
                String selectedEmojiId = selectedButton.getId();
                this.emoji = new MoodEntry();
                switch (selectedEmojiId) {
                    case "happyBtn":
                        this.emoji.setEmoji(Emoji.HAPPY);
                    case "blehBtn":
                        this.emoji.setEmoji(Emoji.BLEH);
                    case "confusedBtn":
                        this.emoji.setEmoji(Emoji.CONFUSED);
                    case "sadBtn":
                        this.emoji.setEmoji(Emoji.SAD);
                    case "angryBtn":
                        this.emoji.setEmoji(Emoji.ANGRY);
                    case "prayingBtn":
                        this.emoji.setEmoji(Emoji.GRATEFUL);
                }

            }
        });
    }

    /**
     * Select a trigger from trigger options
     * @return - selected trigger
     */
    private TriggerEntry storeTriggerSelection() {
        String selectedTrigger = triggerChoiceBox.getValue();
        TriggerEntry trigger = new TriggerEntry();
        switch (selectedTrigger) {
            case "WORK":
                trigger.setTrigger(Trigger.WORK);
            case "SCHOOL":
                trigger.setTrigger(Trigger.SCHOOL);
            case "SOCIAL":
                trigger.setTrigger(Trigger.SOCIAL);
            case "LOVE":
                trigger.setTrigger(Trigger.LOVE);
            case "FAMILY":
                trigger.setTrigger(Trigger.FAMILY);
        }
        return trigger;
    }

    /**
     * Utility method to load a section into the content area
     *
     * @param fxmlFile - parsed fxml file
     */
    private void loadSection(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            AnchorPane newSection = loader.load();  // Load the section FXML
            displayPane.getChildren().setAll(newSection);  // Replace the content of the StackPane
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Compile all user information in a BSON file that can be stored in the database.
     *
     * @param userLog - File that contains all user information
     * @return - userLog BSON file.
     */
    public Document convertUserLogToDocument(UserLog userLog) {
        Document doc = new Document();
        doc.append("logId", userLog.getLogId());
        doc.append("date", userLog.getDate().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));  // Formatting LocalDateTime
        doc.append("moodEntry", userLog.getMoodEntry().toString());
        doc.append("journalEntry", userLog.getJournalEntry().toString());
        doc.append("triggerEntry", userLog.getTriggerEntry().toString());
        doc.append("suggestion", userLog.getSuggestion().toString());
        return doc;
    }
}




