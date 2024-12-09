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

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.bson.types.ObjectId;
import org.mahj.feelBitLogin.UserAccount;
import org.bson.Document;
import com.mongodb.client.model.Filters;
import org.mahj.JournalHistoryController;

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
    private Label popUpLabel;

    @FXML
    void initialize() {
        assert createNewAccount != null : "fx:id=\"createNewAccount\" was not injected: check your FXML file 'Login.fxml'.";
        assert displayPane != null : "fx:id=\"displayPane\" was not injected: check your FXML file 'Login.fxml'.";
        assert loginBtn != null : "fx:id=\"loginBtn\" was not injected: check your FXML file 'Login.fxml'.";
        assert logo != null : "fx:id=\"logo\" was not injected: check your FXML file 'Login.fxml'.";
        assert passwordInput != null : "fx:id=\"passwordInput\" was not injected: check your FXML file 'Login.fxml'.";
        assert usernameInput != null : "fx:id=\"usernameInput\" was not injected: check your FXML file 'Login.fxml'.";
        assert popUpLabel != null : "fx:id=\"popUpLabel\" was not injected: check your FXML file 'Login.fxml'.";

        initEventHandlers();

    }

    public static String userObjectId;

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
            // New UserAccount instance to access existing accounts database
            UserAccount userDatabase = new UserAccount();

            // Retrieve user input for username and password
            String username = usernameInput.getText().strip();
            String password = passwordInput.getText().strip();

            // Check credentials
            Document user = userDatabase.getUserCollection().find(Filters.eq("username", username)).first();

            // Successful case: redirecting user to the app
            if (user != null && user.getString("password").equals(password)) { // Check for info's existence in database
                Document query = new Document("username", username).append("password", password);
                Document userDoc = userDatabase.getUserCollection().find(query).first(); // Find the first matching document
                if (userDoc != null) {
                    // Retrieve the ObjectId
                    ObjectId objectId = userDoc.getObjectId("_id");
                    userObjectId = objectId.toHexString();
                }
                // navigate to homepage
                popUpLabel.setText("Login successful! Redirecting...");
                PauseTransition delay = new PauseTransition(Duration.seconds(1));
                // In LoginController, after successful login

                delay.setOnFinished(e -> {
                    navigateTo("/MainInterface.fxml");
                    loadSection("/MainInterface.fxml");
                });
                delay.play();



            } else { // Unsuccessful case: prompts user to login again
                usernameInput.clear();
                passwordInput.clear();
                popUpLabel.setTextFill(Color.RED);
                popUpLabel.setText("Incorrect username or password! Please try again.");
            }

        });

        createNewAccount.setOnAction(actionEvent -> {
            navigateTo("/CreateAccount.fxml");
            loadSection("/CreateAccount.fxml");
        });


    }

    

}

