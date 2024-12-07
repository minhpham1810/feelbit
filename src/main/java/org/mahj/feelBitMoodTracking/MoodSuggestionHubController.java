/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Aura Chuck Hernandez
 * Section: Section 1 - 9AM
 * Date: 12/7/24
 * Time: 4:30 PM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitMoodTracking
 * Class: MoodSuggestionHubController
 *
 * Description: Controller for the MoodSuggestionHub fxml file (AKA where a user can view
 * their completed journal entry and recieve specialized advice.
 *
 * ****************************************
 */
package org.mahj.feelBitMoodTracking;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;

public class MoodSuggestionHubController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label EntryLabel;

    @FXML
    private Button HomePage;

    @FXML
    private TextArea JournalEntryViewer;

    @FXML
    private ImageView MoodSuggestionBanner;

    @FXML
    private TextArea SuggestionAPIViewer;

    @FXML
    private Label SuggestionLabel;

    @FXML
    void initialize() {
        assert EntryLabel != null : "fx:id=\"EntryLabel\" was not injected: check your FXML file 'MoodSuggestionHub.fxml'.";
        assert HomePage != null : "fx:id=\"HomePage\" was not injected: check your FXML file 'MoodSuggestionHub.fxml'.";
        assert JournalEntryViewer != null : "fx:id=\"JournalEntryViewer\" was not injected: check your FXML file 'MoodSuggestionHub.fxml'.";
        assert MoodSuggestionBanner != null : "fx:id=\"MoodSuggestionBanner\" was not injected: check your FXML file 'MoodSuggestionHub.fxml'.";
        assert SuggestionAPIViewer != null : "fx:id=\"SuggestionAPIViewer\" was not injected: check your FXML file 'MoodSuggestionHub.fxml'.";
        assert SuggestionLabel != null : "fx:id=\"SuggestionLabel\" was not injected: check your FXML file 'MoodSuggestionHub.fxml'.";
    }

}
