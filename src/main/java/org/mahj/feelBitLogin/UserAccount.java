/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jean Marie Ngabonziza
 * Section: 9am section
 * Date: 11/21/24
 * Time: 11:34 AM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitLogin
 * Class: UserAccount
 *
 * Description:
 * This class handles user account management functionalities for a MongoDB database.
 * It provides methods for creating new user accounts, logging in users,
 * and verifying existing usernames.
 *
 * ****************************************
 */
package org.mahj.feelBitLogin;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.mahj.feelBitMoodTracking.MoodEntry;

import java.util.Random;
import java.util.Scanner;

/**
 * The {@code UserAccount} class provides methods to manage user accounts,
 * including account creation, login functionality, and verification of usernames.
 * It interacts with a MongoDB collection to store and retrieve user data.
 */
public class UserAccount {
    /** Random generator used to generate IDs */
    private Random random = new Random();
    /** UserId */
    private static int userId;

    /**
     * Maximum allowed login attempts before the system locks out.
     */
    private int loginAttempts = 3;

    /**
     * Scanner object for reading user input.
     */
    private final Scanner scnr = new Scanner(System.in);

    /**
     * The MongoDB collection storing user account information.
     */
    private final MongoCollection<Document> userCollection;

    public MongoCollection<Document> getUserCollection() {
        return userCollection;
    }

    /**
     * Constructs a {@code UserAccount} instance and initializes the connection
     * to the MongoDB collection "users".
     */
    public UserAccount() {
        this.userCollection = MongoDBConnect.getDatabase().getCollection("users");
    }

    /**
     * Prompts the user to create a new account. The method checks if the username
     * already exists in the database and adds the new user if the username is unique.
     *
     * @return {@code true} if the account was created successfully, {@code false} otherwise.
     */
    public boolean createAccount() {
        System.out.print("Enter your username: ");
        String username = scnr.nextLine();

        System.out.print("Enter your password: ");
        String password = scnr.nextLine();

        if (userExists(username)) {
            System.out.println("Account creation failed: Username already exists.");
            return false;
        }

        Document newUser = new Document("username", username)
                .append("password", password);

        userCollection.insertOne(newUser);
        System.out.println("Account created successfully!");
        return true;
    }

//    /**
//     * Prompts the user to log in by entering their username and password.
//     * The method checks if the credentials match an existing account.
//     * Users are given three attempts to log in before the system locks.
//     *
//     * @return {@code true} if login was successful, {@code false} otherwise.
//     */
//    public boolean login() {
//        while (loginAttempts > 0) {
//            System.out.print("Enter your username: ");
//            String username = scnr.nextLine();
//
//            System.out.print("Enter your password: ");
//            String password = scnr.nextLine();
//
//            Document user = userCollection.find(Filters.eq("username", username)).first();
//            if (user != null && user.getString("password").equals(password)) {
//                System.out.println("Login successful!");
//
//                // Generate a random Id;
//                userId = random.nextInt(500) + 1;
//
//                // After a successful login, ask the user if they want to make a mood entry
//                System.out.print("Would you like to record a mood entry? (yes/no): ");
//                String choice = scnr.nextLine();
//
//                if (choice.equalsIgnoreCase("yes")) {
//                    // Call recordMoodEntry method
//                    MoodEntry.recordMoodEntry(userId);
//                    break;
//                } else {
//                    System.out.println("Goodbye!");
//                }
//                return true;
//            } else {
//                loginAttempts--;
//                System.out.println("Login failed: Incorrect username or password.");
//                if (loginAttempts > 0) {
//                    System.out.println("You have " + loginAttempts + " login attempt(s) left.");
//                } else {
//                    System.out.println("Suspicious activity detected. System locked!");
//                    return false;
//                }
//            }
//        }
//        return false;
//    }

    /**
     * Method to retrieve the userId
     *
     * @return userId
     */
    public static int getID(){
        return userId;
    }

    /**
     * Helper method to check if a username already exists in the database.
     *
     * @param username The username to be checked.
     * @return {@code true} if the username exists, {@code false} otherwise.
     */
    private boolean userExists(String username) {
        return userCollection.find(Filters.eq("username", username)).first() != null;
    }
}
