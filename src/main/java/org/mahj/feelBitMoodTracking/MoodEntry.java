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

import java.util.Date;

public class MoodEntry {
    private Date date;          // Date of the mood entry
    private String time;        // Time of the mood entry
    private Emoji moodEmoji;    // Emoji representing the mood
    private String notes;       // User's notes about the mood
    private Trigger trigger;    // The trigger or event that caused the mood

    // Constructor to initialize MoodEntry
    public MoodEntry(Emoji moodEmoji, Trigger trigger, String notes) {
        this.date = new Date();  // Current date
        this.time = java.time.LocalTime.now().toString();  // Current time
        this.moodEmoji = moodEmoji;
        this.trigger = trigger;
        this.notes = notes;
    }

    // Getters and Setters
    public Date getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public Emoji getMoodEmoji() {
        return moodEmoji;
    }

    public void setMoodEmoji(Emoji moodEmoji) {
        this.moodEmoji = moodEmoji;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Trigger getTrigger() {
        return trigger;
    }

    public void setTrigger(Trigger trigger) {
        this.trigger = trigger;
    }

    @Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Mood: " + moodEmoji.getSymbol() + ", Trigger: " + trigger.getName() + ", Notes: " + notes;
    }
}
