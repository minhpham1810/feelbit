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
 * Class: Trigger
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitMoodTracking;

import org.mahj.feelBitJournaling.Suggestion;

import java.util.ArrayList;
import java.util.List;

public class Trigger {
    private int triggerId;
    private String name;
    private String category;

    // Constructor to initialize Trigger
    public Trigger(int triggerId, String name, String category) {
        this.triggerId = triggerId;
        this.name = name;
        this.category = category;
    }

    // Getters
    public int getTriggerId() {
        return triggerId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    // Method to get suggestions based on the mood and trigger
    public List<Suggestion> getSuggestionsForMood(Emoji mood) {
        // Create a list to store suggestions
        List<Suggestion> suggestions = new ArrayList<>();

        // Define suggestions for each mood and trigger combination
        if (mood == Emoji.HAPPY) {
            if (category.equals("Social")) {
                suggestions.add(new Suggestion("Spend more time with loved ones"));
            } else if (category.equals("Work")) {
                suggestions.add(new Suggestion("Celebrate your achievements"));
            }
        } else if (mood == Emoji.SAD) {
            if (category.equals("Health")) {
                suggestions.add(new Suggestion("Seek support from a therapist"));
            } else if (category.equals("Work")) {
                suggestions.add(new Suggestion("Take a break, relax, and recharge"));
            }
        }

        return suggestions;
    }
}

