/* ***************************************** 
* CSCI 205 - Software Engineering and Design 
* Fall 2024
* Instructor: Prof. Lily
*
* Name: Jean Marie Ngabonziza
* Section: 9am section
* Date: 12/5/24
* Time: 11:51 AM 
* 
* Project: csci205_final_project
* Package: org.mahj
* Class: CreateAccountController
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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.bson.Document;
import org.mahj.feelBitLogin.UserAccount;

public class CreateAccountController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView createAccLogo;

    @FXML
    private Button createAccountBtn;

    @FXML
    private PasswordField crtAccPassword;

    @FXML
    private TextField crtAccUsername;

    @FXML
    private AnchorPane displayPane;

    @FXML
    private Label popUpLabel;

    @FXML
    void initialize() {
        assert createAccLogo != null : "fx:id=\"createAccLogo\" was not injected: check your FXML file 'CreateAccount.fxml'.";
        assert createAccountBtn != null : "fx:id=\"createAccountBtn\" was not injected: check your FXML file 'CreateAccount.fxml'.";
        assert crtAccPassword != null : "fx:id=\"crtAccPassword\" was not injected: check your FXML file 'CreateAccount.fxml'.";
        assert crtAccUsername != null : "fx:id=\"crtAccUsername\" was not injected: check your FXML file 'CreateAccount.fxml'.";
        assert displayPane != null : "fx:id=\"displayPane\" was not injected: check your FXML file 'CreateAccount.fxml'.";
        assert popUpLabel != null : "fx:id=\"popupLabel\" was not injected: check your FXML file 'CreateAccount.fxml'.";

//        createAccountBtn.setOnAction(event -> handleCreateAccount());
        initEventHandlers();

    }

//    private void handleCreateAccount() {
//        String username = crtAccUsername.getText();
//        String password = crtAccPassword.getText();
//
//        if (username.isEmpty() || password.isEmpty()) {
//            System.out.println("Error: All fields must be filled out.");
//            showError("Error: All fields must be filled out.");
//        }
//
//        if (userAccount.createAccount()){
//            System.out.println("Account created successfully.");
////            goToHomeScreen();
//        }
//    }
//
//    private void showError(String errorMsg){
//        Alert alert = new Alert(Alert.AlertType.ERROR);
//        alert.setTitle("Error");
//        alert.setHeaderText("Account Creation Error");
//        alert.setContentText(errorMsg);
//        alert.showAndWait();
//    }
//
//    private void goToHomeScreen() {
//        try {
//            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/HomeScreen.fxml"));
//            Stage stage = (Stage) createAccountBtn.getScene().getWindow();
//            stage.setScene(new Scene(loader.load()));
//        } catch (IO
//    }

    public void initEventHandlers() {
        createAccountBtn.setOnAction(event -> {
            UserAccount userDatabase = new UserAccount();
            String usernameInput = crtAccUsername.getText().strip();
            String passwordInput = crtAccPassword.getText().strip();

            Document query = new Document("username", usernameInput);
            Document existingUser = userDatabase.getUserCollection().find(query).first();

            if (existingUser != null) {
                crtAccUsername.clear();
                crtAccPassword.clear();
                popUpLabel.setTextFill(Color.RED);
                popUpLabel.setText("Username already exists. Please choose a different username.");
            } else {
                Document newUser = new Document()
                        .append("username", usernameInput)
                        .append("password", passwordInput);  // In production, hash the password

                // Insert the new user into the database
                userDatabase.getUserCollection().insertOne(newUser);

                // Navigate to login page
                popUpLabel.setText("Create account successfully. Proceeding to login page...");
                PauseTransition delay = new PauseTransition(Duration.seconds(1));
                delay.setOnFinished(e -> {
                    navigateTo("/Login.fxml");
                    loadSection("/Login.fxml");
                });
                delay.play();
            }
        });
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

}
