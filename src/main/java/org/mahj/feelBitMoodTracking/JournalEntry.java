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
package org.mahj.feelBitMoodTracking;

/**
 * Class representing a journal entry.
 * This class manages creating, viewing, and deleting journal entries.
 */
public class JournalEntry {
//    private int entryId;
    private String content;
//    private LocalDateTime dateTime;

    /**
     * Constructor to create a JournalEntry.
     *
     * @param content the content of the journal entry
     */
    public JournalEntry(String content) {
//        this.entryId = entryId;
        this.content = content;
//        this.dateTime = dateTime;
    }

//    /**
//     * Static method to manage journal entries (create, view, or delete).
//     * Prompts the user to choose an action and performs the corresponding operation.
//     *
//     * @param scanner the scanner object to read user input
//     * @param currentDateTime the current date and time of the journal entry
//     * @return the journal entry created or updated, or null if no entry was created
//     */
//    public static JournalEntry manageJournalEntry(Scanner scanner, LocalDateTime currentDateTime) {
//        JournalEntry journalEntry = null;
//
//        System.out.println("\nWould you like to create a journal entry, view, or delete? (create/view/delete): ");
//        String action = scanner.nextLine();
//
//        switch (action.toLowerCase()) {
//            case "create":
//                System.out.println("Write your journal entry below:");
//                String content = scanner.nextLine();
//                journalEntry = new JournalEntry(1, content, currentDateTime);
//                break;
//            case "view":
//                System.out.println("Journal entry content: (No content available, create one first)");
//                break;
//            case "delete":
//                System.out.println("Journal entry deleted.");
//                break;
//            default:
//                System.out.println("Invalid option.");
//        }
//        return journalEntry;
//    }

    /**
     * Returns a string representation of the JournalEntry object.
     *
     * @return a string describing the JournalEntry
     */
    @Override
    public String toString() {
        return this.content;
    }
}
