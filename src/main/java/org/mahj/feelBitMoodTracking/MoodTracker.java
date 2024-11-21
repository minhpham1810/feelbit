/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Hasiba Hasin Royesh
 * Section: 9:00-10:00AM
 * Date: 09/20/2024
 * Time: 11:06 PM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitMoodTracking
 * Class: moodTracking
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitMoodTracking;

import org.mahj.feelBitJournaling.Suggestion;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class MoodTracker {
    private List<MoodEntry> moodHistory;

    public MoodTracker() {
        this.moodHistory = new ArrayList<>();
    }

    // Method to add a mood entry to the history
    public void addMoodEntry(Emoji moodEmoji, Trigger trigger, String notes) {
        MoodEntry entry = new MoodEntry(moodEmoji, trigger, notes);
        moodHistory.add(entry);
    }

    // Method to get the most recent mood entry
    public MoodEntry getDailyMood() {
        if (!moodHistory.isEmpty()) {
            return moodHistory.get(moodHistory.size() - 1); // Latest entry
        }
        return null;
    }

    // Method to generate mood suggestions
    public List<Suggestion> generateMoodSuggestions(Emoji mood, Trigger trigger) {
        return Suggestion.generateSuggestions(mood, trigger);
    }

    // Method to display the full mood history
    public List<MoodEntry> getMoodHistory() {
        return moodHistory;
    }

    // Main method for user input and interaction
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MoodTracker moodTracker = new MoodTracker();

        // Display available emojis
        System.out.println("How are you feeling today? Please select an emoji:");
        for (Emoji emoji : Emoji.values()) {
            System.out.println(emoji.ordinal() + ". " + emoji.getSymbol() + " - " + emoji.getDescription());
        }

        // Get user input for mood emoji
        int emojiChoice = scanner.nextInt();
        Emoji selectedEmoji = Emoji.values()[emojiChoice];

        // Get user input for mood triggers
        System.out.println("What triggered your mood today?");
        String triggerName = scanner.next();  // Trigger name can be expanded later
        Trigger selectedTrigger = new Trigger(1, triggerName, "General");  // Sample trigger

        // Get user notes
        System.out.println("Do you have any notes or descriptions about your mood?");
        scanner.nextLine();  // Clear the buffer
        String userNotes = scanner.nextLine();

        // Add the entry to the mood tracker
        moodTracker.addMoodEntry(selectedEmoji, selectedTrigger, userNotes);

        // Generate and display suggestions
        List<Suggestion> suggestions = moodTracker.generateMoodSuggestions(selectedEmoji, selectedTrigger);
        System.out.println("Suggested coping mechanisms:");
        for (Suggestion suggestion : suggestions) {
            System.out.println(suggestion.getSuggestionText());
        }

        // Show the mood history
        System.out.println("Mood History: ");
        for (MoodEntry entry : moodTracker.getMoodHistory()) {
            System.out.println(entry);
        }
    }
}
