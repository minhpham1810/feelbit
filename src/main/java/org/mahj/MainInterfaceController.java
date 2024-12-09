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
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * Class to implement the controllers in the Homepage
 * class for feelBit app.
 */
public class MainInterfaceController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView FeelBitLogo;

    @FXML
    private Button LogMoodButton;

    @FXML
    private Button ViewJournalEntryButton;

    @FXML
    private Button Logout;

    @FXML
    private Button ViewStatGraphButton;

    @FXML
    private ImageView WelcomeBanner;

    @FXML
    private AnchorPane displayPane;

    @FXML
    void initialize() {
        assert FeelBitLogo != null : "fx:id=\"FeelBitLogo\" was not injected: check your FXML file 'MainInterface.fxml'.";
        assert LogMoodButton != null : "fx:id=\"LogMoodButton\" was not injected: check your FXML file 'MainInterface.fxml'.";
        assert ViewJournalEntryButton != null : "fx:id=\"ViewJournalEntryButton\" was not injected: check your FXML file 'MainInterface.fxml'.";
        assert Logout != null : "fx:id=\"Logout\" was not injected: check your FXML file 'MainInterface.fxml'.";
        assert ViewStatGraphButton != null : "fx:id=\"ViewStatGraphButton\" was not injected: check your FXML file 'MainInterface.fxml'.";
        assert WelcomeBanner != null : "fx:id=\"WelcomeBanner\" was not injected: check your FXML file 'MainInterface.fxml'.";
        assert displayPane != null : "fx:id=\"displayPane\" was not injected: check your FXML file 'MainInterface.fxml'.";

        initEventHandlers();
        addHoverEffects();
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
     * @param fxmlFile -parsed fxml file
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
     * Implement the buttons in the Homepage.
     */
    public void initEventHandlers() {
        this.LogMoodButton.setOnAction(event -> {
            navigateTo("/LogEmotion.fxml");
            loadSection("/LogEmotion.fxml");
        });
        this.ViewJournalEntryButton.setOnAction(event -> {
            navigateTo("/Journal History.fxml");
            loadSection("/Journal History.fxml");
        });
        this.ViewStatGraphButton.setOnAction(event -> {
            navigateTo("/MoodStats.fxml");
            loadSection("/MoodStats.fxml");
        });
    }

    /**
     * Add effects on the buttons so that they display
     * a different color when hovered over.
     */
    private void addHoverEffects() {
        applyHoverEffect(LogMoodButton);
        applyHoverEffect(ViewJournalEntryButton);
        applyHoverEffect(ViewStatGraphButton);
    }

    /**
     * CSS style for hover effect.
     * @param button -required button
     */
    private void applyHoverEffect(Button button) {
        // Default and hover styles with all necessary attributes
        String defaultStyle = "-fx-background-color: #93E1D8; -fx-text-fill: #223843; -fx-background-radius: 20px;";
        String hoverStyle = "-fx-background-color: #d1e7dd; -fx-text-fill: #223843; -fx-background-radius: 20px;";

        // Set default style
        button.setStyle(defaultStyle);

        // On hover
        button.setOnMouseEntered(event -> button.setStyle(hoverStyle));

        // On exit
        button.setOnMouseExited(event -> button.setStyle(defaultStyle));
    }
}
