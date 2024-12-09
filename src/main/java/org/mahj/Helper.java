/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jean Marie Ngabonziza
 * Section: 9am section
 * Date: 12/9/24
 * Time: 5:17 PM
 *
 * Project: csci205_final_project
 * Package: org.mahj
 * Class: Helper
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class Helper {

    @FXML
    private static AnchorPane displayPane;

    /**
     * Helper function to help move from one page to another.
     *
     * @param fxmlFile - The fxml file parsed.
     */
    public static void navigateTo(String fxmlFile) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(Helper.class.getResource(fxmlFile)));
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
    public static void loadSection(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(Helper.class.getResource(fxmlFile));
            AnchorPane newSection = loader.load();  // Load the section FXML
            displayPane.getChildren().setAll(newSection);  // Replace the content of the StackPane
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}