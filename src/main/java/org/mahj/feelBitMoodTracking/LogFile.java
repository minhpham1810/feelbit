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
import java.nio.file.Paths;
import java.util.Scanner;

public class LogFile {
    private static final String USER_LOG_PACKAGE_PATH = "src/org/mahj/feelBitSerialized";
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Saves an object to a serialized file in the specified package directory.
     *
     * @param userLog - an object containing all the userInfo.
     */
    public static void saveLogs(UserLog userLog) {
        System.out.print("Name the output file: ");
        String fileName = scanner.nextLine() + ".ser";

        try {
            // Create a file that will go in the designated package.
            File file = new File(USER_LOG_PACKAGE_PATH, fileName);

            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
                oos.writeObject(userLog);
                System.out.println("Logs saved successfully.");
        }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Reads a file previously stored as a serialized file.
     * @return - userLog
     */
    public static UserLog loadLogs(String fileName) {
//        String fileToLoad = scanner.nextLine() + ".ser";

        // Construct the full path to the file
//        String filePath = Paths.get(USER_LOG_PACKAGE_PATH, fileName).toAbsolutePath().toString();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (UserLog) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
}
