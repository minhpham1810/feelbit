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
 * Class: MoodEntry
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitMoodTracking;

import org.mahj.feelBitJournaling.JournalEntry;
import org.mahj.feelBitJournaling.Suggestion;

import java.time.LocalDateTime;
import java.util.Scanner;

/**
 * Class representing a mood entry in the system.
 * Contains information about the mood, the selected emoji, the trigger event, and an optional journal entry.
 */
public class MoodEntry {

    private static int idCounter = 1; // Static counter to generate unique IDs
    private int id;
    private Emoji emoji;
    private TriggerEntry trigger;
    private JournalEntry journalEntry;

    /**
     * Constructor to create a MoodEntry.
     *
     * @param emoji        the emoji representing the mood
     * @param trigger      the trigger event that caused the mood
     * @param journalEntry the journal entry associated with the mood (optional)
     */
    public MoodEntry(Emoji emoji, TriggerEntry trigger, JournalEntry journalEntry) {
        this.id = idCounter++; // Assign a unique ID and increment the counter
        this.emoji = emoji;
        this.trigger = trigger;
        this.journalEntry = journalEntry;

    }

    /**
     * Main method to interact with the user and record a mood entry.
     * The user selects an emoji, a trigger, and optionally provides a journal entry.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LocalDateTime currentDateTime = LocalDateTime.now();

        // Select Emoji
        Emoji selectedEmoji = selectEmoji(scanner);

        // Select Trigger (delegating the task to TriggerEntry class)
        TriggerEntry trigger = TriggerEntry.selectTrigger(scanner, currentDateTime);

        // Journal Entry (delegating the task to JournalEntry class)
        JournalEntry journalEntry = JournalEntry.manageJournalEntry(scanner, currentDateTime);

        // Create MoodEntry
        MoodEntry moodEntry = new MoodEntry(selectedEmoji, trigger, journalEntry);

        System.out.println("\nMood Entry Recorded:");
        System.out.println(moodEntry);
        Suggestion suggestion = new Suggestion();
        suggestion.generateSuggestion(journalEntry, trigger, moodEntry);
        System.out.println(suggestion);
    }

    /**
     * Method to prompt the user to select an emoji that represents their mood.
     *
     * @param scanner the scanner object to read user input
     * @return the selected emoji
     */
    private static Emoji selectEmoji(Scanner scanner) {
        Emoji[] emojis = Emoji.values();
        Emoji selectedEmoji = null;
        boolean isEmojiSelected = false;

        while (!isEmojiSelected) {
            System.out.println("How are you feeling today? Choose an emoji:");
            for (int i = 0; i < emojis.length; i++) {
                System.out.println((i + 1) + ". " + emojis[i] + " " + emojis[i].getSymbol());
            }
            System.out.print("Enter your choice (1-" + emojis.length + "): ");
            int emojiChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            selectedEmoji = emojis[emojiChoice - 1];
            System.out.println("You selected: " + selectedEmoji.getSymbol() + " (" + selectedEmoji + ")");

            System.out.print("Would you like to change the emoji? (yes/no): ");
            String changeEmoji = scanner.nextLine();
            if (changeEmoji.equalsIgnoreCase("no")) {
                isEmojiSelected = true;
            }
        }
        return selectedEmoji;
    }

    /**
     * Returns a string representation of the MoodEntry object.
     *
     * @return a string describing the MoodEntry
     */
    @Override
    public String toString() {
        return "MoodEntry [id=" + id + ", emoji=" + emoji.getSymbol() + " (" + emoji + ")" +
                ", trigger=" + trigger +
                ", journalEntry=" + (journalEntry != null ? journalEntry : "No journal entry") + "]";
    }
}