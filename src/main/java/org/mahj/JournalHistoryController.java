//package org.mahj;
//
//import javafx.fxml.FXML;
//import javafx.scene.control.Label;
//import javafx.scene.layout.VBox;
//import org.mahj.feelBitJournaling.Suggestion;
//import org.mahj.feelBitMoodTracking.MoodEntry;
//
//import java.util.List;
//
///**
// * Controller for displaying the journal history of the user.
// * It shows the mood entries along with their suggestions.
// */
//public class JournalHistoryController {
//
//    @FXML
//    private VBox journalHistoryContainer; // VBox to display journal entries
//
//    // Method to load journal history and display it in the FXML container
//    public void loadJournalHistory(List<MoodEntry> moodEntries) {
//        journalHistoryContainer.getChildren().clear(); // Clear existing entries
//
//        // Loop through the mood entries and add each one to the VBox
//        for (int i = 0; i < moodEntries.size(); i++) {
//            MoodEntry moodEntry = moodEntries.get(i);
//            String order = getOrderLabel(i); // Get "First", "Second", "Third", etc.
//
//            // Create labels for the mood entry and suggestion
//            Label moodLabel = new Label(order + ": " + moodEntry.toString());
//            Label suggestionLabel = new Label("Suggestion: " + new Suggestion().generateSuggestion();
//
//            // Add the labels to the VBox
//            journalHistoryContainer.getChildren().addAll(moodLabel, suggestionLabel);
//        }
//    }
//
//    /**
//     * Utility method to return the order label (First, Second, etc.)
//     * @param index The index of the entry
//     * @return The corresponding order label
//     */
//    private String getOrderLabel(int index) {
//        switch (index) {
//            case 0: return "First";
//            case 1: return "Second";
//            case 2: return "Third";
//            case 3: return "Fourth";
//            default: return (index + 1) + "th";
//        }
//    }
//}
