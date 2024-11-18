/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jean Marie Ngabonziza
 * Section: 9am section
 * Date: 11/16/24
 * Time: 6:07 PM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitLogin
 * Class: UserLogin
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
 * Class that allows the user to login in an existing
 * account to access our app.
 */
public class UserLogin {
    /** A counter to keep track of allowed login attempts */
    private static int loginAttempts = 3;

    /**
     * Asks the user for their login credentials and returns true
     * if they successfully login.
     */
    public static Boolean login(){
        Scanner scnr = new Scanner(System.in);

        while (loginAttempts > 0) {
            // Ask user for credentials
            System.out.print("Enter username: ");
            String username = scnr.nextLine().trim();

            System.out.print("Enter password: ");
            String password = scnr.nextLine();

            // Connect to the database and check if the account exists
            try (Connection conn = DBConnection.getConnection()) {
                String sql = "SELECT * FROM public.\"userLogin\" WHERE username = ? AND password = ?";
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, username);
                pstmt.setString(2, password);

                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    System.out.println("Login successful!");
                    return true; // Exit the method
                }
                // Give user chances to login again if the credentials are not
                // working and lock the system after 3 trials.
                else {
                    loginAttempts --;
                    System.out.println("Invalid username or password.");
                    if (loginAttempts > 0) {
                        System.out.println("You have " + loginAttempts + " login attempt(s) left.");
                    }
                    else {
                        System.out.println("Suspicious activity detected. System locked!");
                        break;
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }
}