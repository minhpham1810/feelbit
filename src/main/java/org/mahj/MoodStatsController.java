package org.mahj;


import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;


public class MoodStatsController {


    @FXML
    private ResourceBundle resources;


    @FXML
    private URL location;


    @FXML
    private Label mainLabel;


    @FXML
    private PieChart moodPieChart;


    private Map<String, Integer> moodData;


    @FXML
    private AnchorPane displayPane;


    @FXML
    private Button backBtn;

    private Helper helper;


    @FXML
    void initialize() {
        assert mainLabel != null : "fx:id=\"MoodStatsController\" was not injected: check your FXML file 'MoodStats.fxml'.";
        assert backBtn != null : "fx:id=\"backBtn\" was not injected: check your FXML file 'MoodStats.fxml'.";
        assert displayPane != null : "fx:id=\"displayPane\" was not injected: check your FXML file 'MoodStats.fxml'.";

        // Initialize Helper with the displayPane
        helper = new Helper(displayPane);

        // Initialize the mood data map
        moodData = new HashMap<>();


        // Initialize the chart
        initEventHandlers();

        updateMoodData();
        updateChart();


    }
    // Method to update the mood data from the logs (this should be connected to your data source)
    private void updateMoodData() {
        // Example data (You can fetch this from the user logs or database)
        moodData.put("Happy", 5);
        moodData.put("Sad", 3);
        moodData.put("Angry", 2);
        moodData.put("Bleh", 1);
        moodData.put("Confused", 4);
        moodData.put("Grateful", 6);
    }

    // Method to update the pie chart based on the mood data
    private void updateChart() {
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();

        for (Map.Entry<String, Integer> entry : moodData.entrySet()) {
            pieChartData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
        }

        moodPieChart.setData(pieChartData);
    }

    // Utility method to navigate to another scene
    private void navigateTo(String fxmlFile) {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource(fxmlFile)));
            Stage stage = (Stage) displayPane.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Utility method to load a section into the content area
    private void loadSection(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            AnchorPane newSection = loader.load();  // Load the section FXML
            displayPane.getChildren().setAll(newSection);  // Replace the content of the StackPane
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    private void initEventHandlers() {
        backBtn.setOnAction(event -> {
            helper.navigateTo("/MainInterface.fxml");
            helper.navigateTo("/MainInterface.fxml");
//            navigateTo("/MainInterface.fxml");
//            loadSection("/MainInterface.fxml");
        });
    }

}
