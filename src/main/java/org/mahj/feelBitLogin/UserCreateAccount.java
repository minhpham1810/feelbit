/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jean Marie Ngabonziza
 * Section: 9am section
 * Date: 11/13/24
 * Time: 9:57 PM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitLogin
 * Class: UserAccount
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitLogin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

/**
 * Class that allows the user to create an account for our app.
 */
public class UserCreateAccount {
    /**
     * Creates an account using a username and password
     * both as Strings.
     */
    public static void createAccount() {
        Scanner scnr = new Scanner(System.in);

        while (true) { // Loop to allow the user to try again if the username already exists
            System.out.print("Enter username: ");
            String username = scnr.nextLine();

            System.out.print("Enter password: ");
            String password = scnr.nextLine();

            try (Connection conn = DBConnection.getConnection()) {
                // Step 1: Check if the username already exists
                String checkSql = "SELECT * FROM public.\"userLogin\" WHERE username = ?";
                PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                checkStmt.setString(1, username);
                ResultSet rs = checkStmt.executeQuery();

                if (rs.next()) {
                    // Username already exists
                    System.out.println("This username is already taken. Please try again.");
                    continue; // Go back to the start of the loop
                }

                // Step 2: Insert the new account into the database
                String insertSql = "INSERT INTO public.\"userLogin\"(username, password) VALUES (?, ?)";
                PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                insertStmt.setString(1, username);
                insertStmt.setString(2, password);

                int rowsAffected = insertStmt.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Account created successfully!");
                    scnr.nextLine();
//                    break; // Exit the loop after successful account creation
                }
            } catch (SQLException e) {
                e.printStackTrace();
                break; // Exit if there's an error
            }
        }
    }
}