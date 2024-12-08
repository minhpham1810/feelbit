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

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

import jdk.jfr.Frequency;
import org.mahj.feelBitLogin.UserAccount;

import static org.mahj.feelBitMoodTracking.LogFile.saveLogs;

/**
 * Class representing a mood entry in the system.
 * Contains information about the mood, the selected emoji, the trigger event, and an optional journal entry.
 */
public class MoodEntry implements Serializable {
    private int id;
    private static Emoji emoji;
    private TriggerEntry trigger;
    private JournalEntry journalEntry;

    /**
     * Main method to interact with the user and record a mood entry.
     * The user selects an emoji, a trigger, and optionally provides a journal entry.
     *
     */
    MoodEntry (Emoji emoji, TriggerEntry trigger, JournalEntry journalEntry) {
        this.id = UserAccount.getID();
        this.emoji = emoji;
        this.trigger = trigger;
        this.journalEntry = journalEntry;
    }

    /**
     * Main method to interact with the user and record a mood entry.
     * The user selects an emoji, a trigger, and optionally provides a journal entry.
     *
     * @param id - id the ID of the user
     */
    public static void recordMoodEntry(int id) {
        Scanner scanner = new Scanner(System.in);
        LocalDateTime currentDateTime = LocalDateTime.now();

        // Select Emoji
        Emoji selectedEmoji = selectEmoji(scanner);

        // Select Trigger (delegating the task to TriggerEntry class)
        TriggerEntry trigger = TriggerEntry.selectTrigger(scanner);

        // Journal Entry (delegating the task to JournalEntry class)
        JournalEntry journalEntry = JournalEntry.manageJournalEntry(scanner, currentDateTime);

        // Create MoodEntry
        MoodEntry moodEntry = new MoodEntry(selectedEmoji, trigger, journalEntry);

//        System.out.println("\nMood Entry Recorded:");
//        System.out.println(moodEntry);
        Suggestion suggestion = new Suggestion();
        suggestion.generateSuggestion(journalEntry, trigger, moodEntry);
//        System.out.println(suggestion);

        // STORE everything in the UserLog
        UserLog userLog = new UserLog(id, moodEntry, journalEntry, trigger, suggestion);
        saveLogs(userLog);
        System.out.println(userLog);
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
            isEmojiSelected = true;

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
        return "MoodEntry{" +
                "id = " + id +
                ", emoji = " + emoji +
                ", trigger = " + trigger +
                ", journalEntry = " + journalEntry +
                '}';
    }
}

