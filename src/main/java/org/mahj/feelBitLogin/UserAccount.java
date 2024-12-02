///* *****************************************
// * CSCI 205 - Software Engineering and Design
// * Fall 2024
// * Instructor: Prof. Lily
// *
// * Name: Jean Marie Ngabonziza
// * Section: 9am section
// * Date: 11/21/24
// * Time: 11:34 AM
// *
// * Project: csci205_final_project
// * Package: org.mahj.feelBitLogin
// * Class: MongoLogin
// *
// * Description:
// *
// * ****************************************
// */
//package org.mahj.feelBitLogin;
//
//import com.mongodb.client.MongoCollection;
//import com.mongodb.client.model.Filters;
//import org.bson.Document;
//
//public class MongoLogin {
//
//    private final MongoCollection<Document> userCollection;
//
//    public MongoLogin() {
//        this.userCollection = MongoDBConnect.getDatabase().getCollection("users");
//    }
//
//    // Method to create a new user account
//    public boolean createAccount(String username, String password) {
//        if (userExists(username)) {
//            System.out.println("Account creation failed: Username already exists.");
//            return false;
//        }
//
//        Document newUser = new Document("username", username)
//                .append("password", password);
//
//        userCollection.insertOne(newUser);
//        System.out.println("Account created successfully!");
//        return true;
//    }
//
//    // Method to log in a user
//    public boolean login(String username, String password) {
//        Document user = userCollection.find(Filters.eq("username", username)).first();
//
//        if (user != null && user.getString("password").equals(password)) {
//            System.out.println("Login successful!");
//            return true;
//        }
//
//        System.out.println("Login failed: Invalid username or password.");
//        return false;
//    }
//
//    // Helper method to check if a username already exists
//    private boolean userExists(String username) {
//        return userCollection.find(Filters.eq("username", username)).first() != null;
//    }
//}


/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jean Marie Ngabonziza
 * Section: 9am section
 * Date: 11/21/24
 * Time: 11:34 AM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitLogin
 * Class: MongoLogin
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitLogin;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.Document;
import org.mahj.feelBitMoodTracking.MoodEntry;

import java.util.Scanner;

public class UserAccount {
    private int loginAttempts = 3;

    /** Scanner object */
    private Scanner scnr = new Scanner(System.in);

    private final MongoCollection<Document> userCollection;

    public UserAccount() {
        this.userCollection = MongoDBConnect.getDatabase().getCollection("users");
    }

    // Method to create a new user account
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

    // Method to log in a user
    public boolean login() {
        while(loginAttempts > 0) {
            System.out.print("Enter your username: ");
            String username = scnr.nextLine();

            System.out.print("Enter your password: ");
            String password = scnr.nextLine();

            Document user = userCollection.find(Filters.eq("username", username)).first();
            if (user != null && user.getString("password").equals(password)) {
                System.out.println("Login successful!");
                // After successful login, ask the user if they want to make a mood entry
                System.out.print("Would you like to record a mood entry? (yes/no): ");
                String choice = scnr.nextLine();

                if (choice.equalsIgnoreCase("yes")) {
                    // Call the MoodEntry main method or any method that handles the mood entry
                    MoodEntry.main(new String[]{});  // Call the MoodEntry class
                } else {
                    System.out.println("Goodbye!");
                }
                return true;
            }
            else {
                loginAttempts--;
                System.out.println("Login failed: Incorrect username or password.");
                if (loginAttempts > 0) {
                    System.out.println("You have " + loginAttempts + " login attempt(s) left.");
                }
                else {
                    System.out.println("Suspicious activity detected. System locked!");
                    return false;
                }
            }
        }
        return false;
    }

    // Helper method to check if a username already exists
    private boolean userExists(String username) {
        return userCollection.find(Filters.eq("username", username)).first() != null;
    }

}

