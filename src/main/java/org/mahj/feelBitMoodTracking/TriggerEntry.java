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

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Scanner;

/**
 * Class representing a trigger event that causes a mood.
 * A trigger is associated with a category (e.g., work, family) and a timestamp.
 */
public class TriggerEntry implements Serializable {
    /** Enum value for a trigger option */
    private Trigger trigger;  // Use Trigger (uppercase T)

    public void setTrigger(Trigger trigger) {
        this.trigger = trigger;
    }

    /**
     * Constructor to create a TriggerEntry.
     */
    public TriggerEntry() {
        this.trigger = null;

    }

//    /**
//     * Static method to prompt the user to select a trigger.
//     * The user can choose from predefined categories or specify a custom trigger.
//     *
//     * @param scanner       the scanner object to read user input
//     * @return a new TriggerEntry based on user input
//     */
//    public static TriggerEntry selectTrigger(Scanner scanner) {
//        Trigger selectedTrigger = null;
//        boolean isTriggerSelected = false;
//
//        while (!isTriggerSelected) {
//            System.out.println("\nWhat triggered this mood? Choose a category:");
//            for (int i = 0; i < Trigger.values().length; i++) {
//                System.out.println((i + 1) + ". " + Trigger.values()[i]);
//            }
//            System.out.print("Enter your choice (1-" + Trigger.values().length + "): ");
//            int triggerChoice = scanner.nextInt();
//            scanner.nextLine(); // Consume newline
//            selectedTrigger = Trigger.values()[triggerChoice - 1];
//
//            isTriggerSelected = true;
//        }
//
//        return new TriggerEntry(selectedTrigger);
//    }

    /**
     * Returns a string representation of the TriggerEntry object.
     *
     * @return a string describing the TriggerEntry
     */
    @Override
    public String toString() {
        return this.trigger.toString();
    }
}