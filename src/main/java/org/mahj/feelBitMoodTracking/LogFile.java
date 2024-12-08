/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jean Marie Ngabonziza
 * Section: 9am section
 * Date: 12/7/24
 * Time: 6:10 PM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitMoodTracking
 * Class: LogFile
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitMoodTracking;


import java.io.*;
import java.util.Scanner;

public class LogFile {
    private static Scanner scanner = new Scanner(System.in);

    // Save data to file
    public static void saveLogs(UserLog userLog) {
        System.out.print("Name the output file: ");
        String fileName = scanner.nextLine() + ".ser";

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(userLog);
            System.out.println("Logs saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Retrieve data from a file
    public static UserLog loadLogs() {
        System.out.print("Which file do you want to load? : ");
        String fileToLoad = scanner.nextLine() + ".ser";
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileToLoad))) {
            return (UserLog) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
}
