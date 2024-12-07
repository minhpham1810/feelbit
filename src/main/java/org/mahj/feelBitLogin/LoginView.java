//package org.mahj.feelBitLogin;
//
//import javafx.application.Application;
//import javafx.geometry.Insets;
//import javafx.stage.Stage;
//import javafx.scene.Scene;
//import javafx.scene.control.*;
//import javafx.scene.layout.*;
//
//
//public class LoginView extends Application {
//
//    @Override
//    public void start(Stage primaryStage) {
//        LoginControl controller = new LoginControl();
//
//        Label usernameLabel = new Label("Username:");
//        TextField usernameField = new TextField();
//
//        Label passwordLabel = new Label("Password:");
//        PasswordField passwordField = new PasswordField();
//
//        Button loginButton = new Button("Login");
//        loginButton.setOnAction(e -> controller.handleLogin(usernameField, passwordField));
//
//        Button createAccountButton = new Button("Create Account");
//        createAccountButton.setOnAction(e -> controller.handleCreateAccount(usernameField, passwordField));
//
//        VBox layout = new VBox(10, usernameLabel, usernameField, passwordLabel, passwordField, loginButton, createAccountButton);
//        layout.setPadding(new Insets(20));
//
//        Scene scene = new Scene(layout, 300, 200);
//
//        primaryStage.setScene(scene);
//        primaryStage.setTitle("FeelBit Login");
//        primaryStage.show();
//    }
//
//    public static void main(String[] args) {
//        launch(args);
//    }
//}
//
