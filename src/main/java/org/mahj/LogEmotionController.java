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

public class LogEmotionController {

    @FXML
    private AnchorPane displayPane;

    @FXML
    private TextArea journalTextArea;

    @FXML
    private Button submitBtn;

    @FXML
    private ComboBox<String> triggerChoiceBox;

    @FXML
    private HBox emojiChoices;

    @FXML
    private ToggleButton happyBtn;

    @FXML
    private ToggleButton sadBtn;

    @FXML
    private ToggleButton blehBtn;

    @FXML
    private ToggleButton confusedBtn;

    @FXML
    private ToggleButton angryBtn;

    @FXML
    private ToggleButton prayingBtn;

    @FXML
    private Button backBtn;

    public UserLog currentLog;
    public MoodEntry emoji;
    public static String journalDisplay;
    public static String suggestionDisplay;

    @FXML
    void initialize() {
        assert displayPane != null : "fx:id=\"displayPane\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert journalTextArea != null : "fx:id=\"journalTextArea\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert submitBtn != null : "fx:id=\"submitBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert triggerChoiceBox != null : "fx:id=\"triggerChoiceBox\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert emojiChoices != null : "fx:id=\"emojiChoices\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert happyBtn != null : "fx:id=\"happyBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert sadBtn != null : "fx:id=\"sadBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert blehBtn != null : "fx:id=\"blehBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert confusedBtn != null : "fx:id=\"confusedBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert angryBtn != null : "fx:id=\"angryBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert prayingBtn != null : "fx:id=\"prayingBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";
        assert backBtn != null : "fx:id=\"backBtn\" was not injected: check your FXML file 'LogEmotion.fxml'.";

        this.triggerChoiceBox.getItems().addAll("<TRIGGER>", "WORK", "SCHOOL", "SOCIAL", "LOVE", "FAMILY", "CUSTOM");

        initEventHandlers();
        addEmojiPressEffects();
    }

    public void initEventHandlers() {
        this.backBtn.setOnAction(event -> navigateTo("/MainInterface.fxml"));

        this.submitBtn.setOnAction(event -> {
            String inputText = journalTextArea.getText();
            JournalEntry journalEntry = new JournalEntry(inputText);

            String selectedTrigger = triggerChoiceBox.getValue();
            TriggerEntry trigger = new TriggerEntry();
            if (selectedTrigger != null) {
                switch (selectedTrigger) {
                    case "WORK":
                        trigger.setTrigger(Trigger.WORK);
                        break;
                    case "SCHOOL":
                        trigger.setTrigger(Trigger.SCHOOL);
                        break;
                    case "SOCIAL":
                        trigger.setTrigger(Trigger.SOCIAL);
                        break;
                    case "LOVE":
                        trigger.setTrigger(Trigger.LOVE);
                        break;
                    case "FAMILY":
                        trigger.setTrigger(Trigger.FAMILY);
                        break;
                }
            }

            Suggestion suggestion = new Suggestion();
            suggestion.generateSuggestion(journalEntry, trigger, this.emoji);

            currentLog = new UserLog(LoginController.userObjectId, this.emoji, journalEntry, trigger, suggestion);
            MongoCollection<Document> userLogDatabase = MongoDBConnect.getDatabase().getCollection("userLogs");
            Document userLogDoc = convertUserLogToDocument(currentLog);
            userLogDatabase.insertOne(userLogDoc);

            journalDisplay = journalEntry.toString();
            suggestionDisplay = suggestion.toString();

            navigateTo("/MoodSuggestionHub.fxml");
        });

        ToggleGroup group = new ToggleGroup();
        happyBtn.setToggleGroup(group);
        sadBtn.setToggleGroup(group);
        blehBtn.setToggleGroup(group);
        confusedBtn.setToggleGroup(group);
        angryBtn.setToggleGroup(group);
        prayingBtn.setToggleGroup(group);

        group.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                ToggleButton selectedButton = (ToggleButton) newValue.getToggleGroup().getSelectedToggle();
                if (selectedButton != null) {
                    String selectedEmojiId = selectedButton.getId();
                    this.emoji = new MoodEntry();
                    switch (selectedEmojiId) {
                        case "happyBtn":
                            this.emoji.setEmoji(Emoji.HAPPY);
                            break;
                        case "sadBtn":
                            this.emoji.setEmoji(Emoji.SAD);
                            break;
                        case "blehBtn":
                            this.emoji.setEmoji(Emoji.BLEH);
                            break;
                        case "confusedBtn":
                            this.emoji.setEmoji(Emoji.CONFUSED);
                            break;
                        case "angryBtn":
                            this.emoji.setEmoji(Emoji.ANGRY);
                            break;
                        case "prayingBtn":
                            this.emoji.setEmoji(Emoji.GRATEFUL);
                            break;
                    }
                }
            }
        });
    }

    private void addEmojiPressEffects() {
        applyPressEffect(happyBtn);
        applyPressEffect(sadBtn);
        applyPressEffect(blehBtn);
        applyPressEffect(confusedBtn);
        applyPressEffect(angryBtn);
        applyPressEffect(prayingBtn);
    }

    private void applyPressEffect(ToggleButton button) {
        String defaultStyle = "-fx-background-color: transparent;";
        String pressedStyle = "-fx-background-color: #d1e7dd;";

        button.setStyle(defaultStyle);

        button.setOnMousePressed(event -> button.setStyle(pressedStyle));
        button.setOnMouseReleased(event -> button.setStyle(defaultStyle));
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

    public Document convertUserLogToDocument(UserLog userLog) {
        Document doc = new Document();
        doc.append("logId", userLog.getLogId());
        doc.append("date", userLog.getDate().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        doc.append("moodEntry", userLog.getMoodEntry().toString());
        doc.append("journalEntry", userLog.getJournalEntry().toString());
        doc.append("triggerEntry", userLog.getTriggerEntry().toString());
        doc.append("suggestion", userLog.getSuggestion().toString());
        return doc;
    }
}
