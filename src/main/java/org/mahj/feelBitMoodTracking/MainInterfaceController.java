/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Aura Chuck Hernandez
 * Section: Section 1 - 9AM
 * Date: 12/6/24
 * Time: 6:23 PM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitMoodTracking
 * Class: MainInterfaceController
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitMoodTracking;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;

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
    private Button ViewStatGraphButton;

    @FXML
    private ImageView WelcomeBanner;

    @FXML
    void initialize() {
        assert FeelBitLogo != null : "fx:id=\"FeelBitLogo\" was not injected: check your FXML file 'MainInterface.fxml'.";
        assert LogMoodButton != null : "fx:id=\"LogMoodButton\" was not injected: check your FXML file 'MainInterface.fxml'.";
        assert ViewJournalEntryButton != null : "fx:id=\"ViewJournalEntryButton\" was not injected: check your FXML file 'MainInterface.fxml'.";
        assert ViewStatGraphButton != null : "fx:id=\"ViewStatGraphButton\" was not injected: check your FXML file 'MainInterface.fxml'.";
        assert WelcomeBanner != null : "fx:id=\"WelcomeBanner\" was not injected: check your FXML file 'MainInterface.fxml'.";

    }
}
