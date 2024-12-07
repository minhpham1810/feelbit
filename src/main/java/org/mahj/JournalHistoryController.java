package org.mahj;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

public class JournalHistoryController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Label JournalHistory;

    @FXML
    private AnchorPane JournalHistoryController;

    @FXML
    private Button backButton;

    @FXML
    private Label description;

    @FXML
    private ComboBox<?> journalComboBox;

    @FXML
    private AnchorPane displayPane;


    @FXML
    void initialize() {
        assert JournalHistory != null : "fx:id=\"JournalHistory\" was not injected: check your FXML file 'Journal History.fxml'.";
        assert JournalHistoryController != null : "fx:id=\"JournalHistoryController\" was not injected: check your FXML file 'Journal History.fxml'.";
        assert backButton != null : "fx:id=\"backButton\" was not injected: check your FXML file 'Journal History.fxml'.";
        assert description != null : "fx:id=\"description\" was not injected: check your FXML file 'Journal History.fxml'.";
        assert journalComboBox != null : "fx:id=\"journalComboBox\" was not injected: check your FXML file 'Journal History.fxml'.";
        assert displayPane != null : "fx:id=\"displayPane\" was not injected: check your FXML file 'Journal History.fxml'.";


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

    public void initEventHandlers() {
        this.backButton.setOnAction(event -> {
            loadSection("/MainInterface.fxml");
        });
}
}
