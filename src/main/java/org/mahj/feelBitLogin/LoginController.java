package org.mahj.feelBitLogin;

import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    private final UserAccount userAccount;

    public LoginController() {
        userAccount = new UserAccount();
    }

    public void handleLogin(TextField usernameField, PasswordField passwordField) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (userAccount.login()) {
            showAlert("Success", "Login successful!");
        } else {
            showAlert("Error", "Login failed. Check your credentials.");
        }
    }

    public void handleCreateAccount(TextField usernameField, PasswordField passwordField) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (userAccount.createAccount()) {
            showAlert("Success", "Account created successfully!");
        } else {
            showAlert("Error", "Account creation failed. Username might already exist.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
