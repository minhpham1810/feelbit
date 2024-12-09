package org.mahj;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * Class to implement the controllers in the journal history page.
 */
public class JournalHistoryController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button backBtn;

    @FXML
    private Label description;

    @FXML
    private ComboBox<?> journalComboBox;

    @FXML
    private AnchorPane displayPane;



    @FXML
    void initialize() {
        assert backBtn != null : "fx:id=\"backBtn\" was not injected: check your FXML file 'Journal History.fxml'.";
        assert description != null : "fx:id=\"description\" was not injected: check your FXML file 'Journal History.fxml'.";
        assert journalComboBox != null : "fx:id=\"journalComboBox\" was not injected: check your FXML file 'Journal History.fxml'.";
        assert displayPane != null : "fx:id=\"displayPane\" was not injected: check your FXML file 'Journal History.fxml'.";

        initEventHandlers();

    }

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
     * Utility method to load a section into the content area
     *
     * @param fxmlFile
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
     * Implements the back button to navigate back to the Home page.
     */
    private void initEventHandlers() {
        backBtn.setOnAction(event -> {
            navigateTo("/MainInterface.fxml");
            loadSection("/MainInterface.fxml");
        });
    }

}
