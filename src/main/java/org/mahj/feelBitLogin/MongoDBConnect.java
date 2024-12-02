/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Jean Marie Ngabonziza
 * Section: 9am section
 * Date: 11/18/24
 * Time: 7:24 PM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitLogin
 * Class: MongoDB
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitLogin;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoDBConnect {
    private static final String CONNECTION_URI = "mongodb+srv://jnn004:juma12@cluster0.3pcc4.mongodb.net" +
            "/?retryWrites=true&w=majority&appName=Cluster0";
    private static final String DATABASE_NAME = "userDB"; // Database name

    private static MongoClient mongoClient;
    private static MongoDatabase database;

    static {
        try {
            mongoClient = MongoClients.create(CONNECTION_URI);
            database = mongoClient.getDatabase(DATABASE_NAME);
            System.out.println("Connected to MongoDB successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Failed to connect to MongoDB");
        }
    }

    public static MongoDatabase getDatabase() {
        return database;
    }

    public static void closeConnection() {
        if (mongoClient != null) {
            mongoClient.close();
            System.out.println("Connection to MongoDB closed");
        }
    }
}


