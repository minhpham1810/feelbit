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

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:5432/login_info";
    private static final String USERNAME = "username";
    private static final String PASSWORD = "your_password";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}