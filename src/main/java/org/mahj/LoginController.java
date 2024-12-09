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

/**
 * Class that is used to implement the controllers in the login page.
 */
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

    private Helper helper;

    @FXML
    void initialize() {
        assert createNewAccount != null : "fx:id=\"createNewAccount\" was not injected: check your FXML file 'Login.fxml'.";
        assert displayPane != null : "fx:id=\"displayPane\" was not injected: check your FXML file 'Login.fxml'.";
        assert loginBtn != null : "fx:id=\"loginBtn\" was not injected: check your FXML file 'Login.fxml'.";
        assert logo != null : "fx:id=\"logo\" was not injected: check your FXML file 'Login.fxml'.";
        assert passwordInput != null : "fx:id=\"passwordInput\" was not injected: check your FXML file 'Login.fxml'.";
        assert usernameInput != null : "fx:id=\"usernameInput\" was not injected: check your FXML file 'Login.fxml'.";
        assert popUpLabel != null : "fx:id=\"popUpLabel\" was not injected: check your FXML file 'Login.fxml'.";

        // Initialize Helper with the displayPane
        helper = new Helper(displayPane);

        initEventHandlers();

    }

    /** the userId for every user */
    public static String userObjectId;



    /**
     * Implement the functionality of the login button and
     * inputting login credentials.
     */
    public void initEventHandlers() {
        loginBtn.setOnAction(event -> {
            // New UserAccount instance to access an existing accounts database
            UserAccount userDatabase = new UserAccount();

            // Retrieve user input for username and password
            String username = usernameInput.getText().strip();
            String password = passwordInput.getText().strip();

            // Check credentials
            Document user = userDatabase.getUserCollection().find(Filters.eq("username", username)).first();

            // Successful case: redirecting user to the app
            redirectUser(user, password, username, userDatabase);

        });

        createNewAccount.setOnAction(actionEvent -> {
            helper.navigateTo("/CreateAccount.fxml");
            helper.loadSection("/CreateAccount.fxml");
//            navigateTo("/CreateAccount.fxml");
//            loadSection("/CreateAccount.fxml");
        });


    }

    /**
     * Redirecting the user to the homepage after a successful login.
     * @param user - Registered user in the database
     * @param password - user's password
     * @param username - user's registered username
     * @param userDatabase - storage for login credentials.
     */
    private void redirectUser(Document user, String password, String username, UserAccount userDatabase) {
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

            delay.setOnFinished(e -> {
                helper.navigateTo("/MainInterface.fxml");
                helper.loadSection("/MainInterface.fxml");
//                navigateTo("/MainInterface.fxml");
//                loadSection("/MainInterface.fxml");
            });
            delay.play();

        } else { // Unsuccessful case: prompts user to log in again
            usernameInput.clear();
            passwordInput.clear();
            popUpLabel.setTextFill(Color.RED);
            popUpLabel.setText("Incorrect username or password! Please try again.");
        }
    }
}

