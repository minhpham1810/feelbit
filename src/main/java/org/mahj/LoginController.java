/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: MINH PHAM
 * Section: YOUR SECTION
 * Date: 12/4/2024
 * Time: 12:52 AM
 *
 * Project: csci205_final_project
 * Package: org.mahj
 * Class: FeelBitController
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
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Hyperlink createNewAccount;

    @FXML
    private AnchorPane displayPane;

    @FXML
    private Button loginBtn;

    @FXML
    private ImageView logo;

    @FXML
    private PasswordField passwordInput;

    @FXML
    private TextField usernameInput;

    @FXML
    void initialize() {
        assert createNewAccount != null : "fx:id=\"createNewAccount\" was not injected: check your FXML file 'Login.fxml'.";
        assert displayPane != null : "fx:id=\"displayPane\" was not injected: check your FXML file 'Login.fxml'.";
        assert loginBtn != null : "fx:id=\"loginBtn\" was not injected: check your FXML file 'Login.fxml'.";
        assert logo != null : "fx:id=\"logo\" was not injected: check your FXML file 'Login.fxml'.";
        assert passwordInput != null : "fx:id=\"passwordInput\" was not injected: check your FXML file 'Login.fxml'.";
        assert usernameInput != null : "fx:id=\"usernameInput\" was not injected: check your FXML file 'Login.fxml'.";

        initEventHandlers();

    }

    public void navigateTo(String fxmlFile) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlFile)));
            Stage stage = (Stage) displayPane.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Utility method to load a section into the content area
    public void loadSection(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            AnchorPane newSection = loader.load();  // Load the section FXML
            displayPane.getChildren().setAll(newSection);  // Replace the content of the StackPane
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void initEventHandlers() {
        loginBtn.setOnAction(event -> {
            navigateTo("/MainInterface.fxml");
            loadSection("/MainInterface.fxml");
        });
    }

    

}

