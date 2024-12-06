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

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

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
    void initialize() {
        assert createAccLogo != null : "fx:id=\"createAccLogo\" was not injected: check your FXML file 'createAccount.fxml'.";
        assert createAccountBtn != null : "fx:id=\"createAccountBtn\" was not injected: check your FXML file 'createAccount.fxml'.";
        assert crtAccPassword != null : "fx:id=\"crtAccPassword\" was not injected: check your FXML file 'createAccount.fxml'.";
        assert crtAccUsername != null : "fx:id=\"crtAccUsername\" was not injected: check your FXML file 'createAccount.fxml'.";

    }

}
