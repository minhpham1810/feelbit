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
 * Class: TriggerEntry
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitMoodTracking;

import java.time.LocalDateTime;
import java.util.Scanner;

/**
 * Class representing a trigger event that causes a mood.
 * A trigger is associated with a category (e.g., work, family) and a timestamp.
 */
public class TriggerEntry {
    private int triggerId;
    private String category;
    private Trigger trigger;  // Use Trigger (uppercase T)
    private LocalDateTime dateTime;

    /**
     * Constructor to create a TriggerEntry.
     *
     * @param triggerId the unique identifier for the trigger
     * @param category  the category of the trigger (e.g., work, school)
     * @param trigger   the specific trigger event (e.g., WORK, FAMILY)
     * @param dateTime  the date and time when the trigger occurred
     */
    public TriggerEntry(int triggerId, String category, Trigger trigger, LocalDateTime dateTime) {
        this.triggerId = triggerId;
        this.category = category;
        this.trigger = trigger;
        this.dateTime = dateTime;
    }

    /**
     * Static method to prompt the user to select a trigger.
     * The user can choose from predefined categories or specify a custom trigger.
     *
     * @param scanner       the scanner object to read user input
     * @param currentDateTime the current date and time of the trigger event
     * @return a new TriggerEntry based on user input
     */
    public static TriggerEntry selectTrigger(Scanner scanner, LocalDateTime currentDateTime) {
        Trigger selectedTrigger = null;
        boolean isTriggerSelected = false;

        while (!isTriggerSelected) {
            System.out.println("\nWhat triggered this mood? Choose a category:");
            for (int i = 0; i < Trigger.values().length; i++) {
                System.out.println((i + 1) + ". " + Trigger.values()[i]);
            }
            System.out.print("Enter your choice (1-" + Trigger.values().length + "): ");
            int triggerChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            selectedTrigger = Trigger.values()[triggerChoice - 1];

            System.out.print("You selected: " + selectedTrigger + ". Would you like to change the trigger? (yes/no): ");
            String changeTrigger = scanner.nextLine();
            if (changeTrigger.equalsIgnoreCase("no")) {
                isTriggerSelected = true;
            }
        }

        return new TriggerEntry(1, selectedTrigger.name(), selectedTrigger, currentDateTime);
    }

    /**
     * Returns a string representation of the TriggerEntry object.
     *
     * @return a string describing the TriggerEntry
     */
    @Override
    public String toString() {
        return "TriggerEntry [triggerId=" + triggerId + ", category=" + category + ", trigger=" + trigger + ", dateTime=" + dateTime + "]";
    }
}