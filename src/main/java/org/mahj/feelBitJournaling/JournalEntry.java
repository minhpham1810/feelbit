/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: MINH PHAM
 * Section: YOUR SECTION
 * Date: 11/13/2024
 * Time: 8:27 PM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitJournaling
 * Class: JournalEntry
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitJournaling;


import com.google.gson.JsonObject;
import java.util.Scanner;
import java.time.LocalDateTime;


/**
 * The class representing user's entry
 */
public class JournalEntry {


    /**
     * Initialize an empty {@link JsonObject} to store user entry
     */
    private JsonObject content;


    private int entryId;


    private LocalDateTime entryDate;


    private Emoji emoji;


    public JsonObject getContent() {
        return content;
    }


    public int getEntryId() {
        return entryId;
    }


    public LocalDateTime getEntryDate() {
        return entryDate;
    }


    public Emoji getEmoji() {
        return emoji;
    }


    /**
     * Constructor for journal entry
     */
    public JournalEntry() {


        this.content = null;
        this.entryId = 0;
        this.entryDate = LocalDateTime.now();
        this.emoji = null;
    }


    /**
     * Prompt user to input their journal entry
     */
    public void getUserPrompt() {
        Scanner scnr = new Scanner(System.in);
        JsonObject journalEntry = new JsonObject();
        String userInput = scnr.nextLine();
        journalEntry.addProperty("text",
                "On a happiness scale of 1 to 10, respond to this journal entry: \"" + userInput +
                        "\"");
        JsonObject contentJson = new JsonObject();
        contentJson.add("parts", journalEntry);


        JsonObject requestJson = new JsonObject();
        requestJson.add("contents", contentJson);


        this.content = requestJson;
    }
}
