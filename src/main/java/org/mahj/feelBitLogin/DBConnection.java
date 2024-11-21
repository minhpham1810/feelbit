/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jean Marie Ngabonziza
 * Section: 9am section
 * Date: 11/13/24
 * Time: 9:45 PM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitLogin
 * Class: DBConnection
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitLogin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Class that is used to connect the app to the database
 * that will store account information.
 */
public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/login_info?currentSchema=public";
    private static final String URL2 = "jdbc:postgresql://localhost:5433/login_info?currentSchema=public";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "juma12";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}