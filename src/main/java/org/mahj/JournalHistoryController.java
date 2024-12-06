package org.mahj;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

import org.mahj.feelBitMoodTracking.MoodEntry;

public class JournalHistoryController {

    @FXML
    private ComboBox<String> journalComboBox;

    // ObservableList to hold MoodEntry summaries
    private ObservableList<String> journalEntries = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Bind the ComboBox to the journal entries list
        journalComboBox.setItems(journalEntries);
    }

    /**
     * Method to add a new MoodEntry and update the ComboBox.
     *
     * @param moodEntry the MoodEntry object to add
     */
    public void addMoodEntry(MoodEntry moodEntry) {
        if (moodEntry != null) {
            // Add the entry's string representation to the ComboBox
            journalEntries.add(moodEntry.toString());
        }
    }
}

