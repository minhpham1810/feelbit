/* *****************************************  
* CSCI 205 - Software Engineering and Design  
* Fall 2024 
* Instructor: Prof. Lily 
* 
* Name: MINH PHAM
* Section: YOUR SECTION 
* Date: 12/6/2024 
* Time: 6:38 PM  
*   
* Project: csci205_final_project 
* Package: org.mahj.feelBitMoodTracking 
* Class: UserLog 
* 
* Description:  
*   
* **************************************** 
*/ 
package org.mahj.feelBitMoodTracking;

import java.time.LocalDateTime;

public class UserLog {

    private int logId;
    private LocalDateTime date;
    private MoodEntry moodEntry;
    private JournalEntry journalEntry;
    private TriggerEntry triggerEntry;
    private Suggestion suggestion;

    public UserLog(MoodEntry moodEntry, JournalEntry journalEntry, TriggerEntry triggerEntry, Suggestion suggestion,
                   int logId) {
        this.date = LocalDateTime.now();
        this.logId = logId;
        this.moodEntry = moodEntry;
        this.journalEntry = journalEntry;
        this.triggerEntry = triggerEntry;
        this.suggestion = suggestion;
    }
}