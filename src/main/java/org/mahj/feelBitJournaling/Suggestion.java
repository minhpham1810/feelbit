/* *****************************************
 * CSCI 205 - Software Engineering and Design
 * Fall 2024
 * Instructor: Prof. Lily
 *
 * Name: Hasiba Hasin Royesh
 * Section: 9:00-10:00AM
 * Date: 09/20/2024
 * Time: 11:06 PM
 *
 * Project: csci205_final_project
 * Package: org.mahj.feelBitJournaling
 * Class: Suggestion
 *
 * Description:
 *
 * ****************************************
 */
package org.mahj.feelBitJournaling;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/**
 * The class that generates text in response of user's journal entry using Google Gemini API
 */
public class Suggestion {

    /**
     * Our API key
     */
    private static final String API_KEY = "AIzaSyDLay1OVMSqQD1wWsk70QpmnWOmj4otwGc";

    /**
     * The link used to call the API
     */
    private static final String ENDPOINT = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1" +
            ".5-flash-latest:generateContent?key=" + API_KEY;

    public Suggestion(String s) {
    }

    public static void main(String[] args) {
        System.out.println("Welcome to FeelBit!");
        System.out.print("Tell me how you are feeling today:");
        String response = getApiResponse();
        System.out.println("Processing your entry...");


        String generatedText = parseGeneratedText(response);

        System.out.println("Response: " + generatedText);
    }
    /**
     * Returns the AI's response to user's journal entry
     * @return the {@link String} representing AI's response
     */
    private static String getApiResponse() {
        try {
            HttpURLConnection conn = loadJournalEntry();

            try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                StringBuilder response = new StringBuilder();
                String responseLine;
                while ((responseLine = br.readLine()) != null) {
                    response.append(responseLine.trim());
                }
                return response.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "There was an error processing your entry. Please try again later.";
        }
    }

    /**
     * Send a HTTP request with user entry to the API
     * @return The {@link HttpURLConnection} awaiting response
     * @throws IOException when connection fails
     */
    private static HttpURLConnection loadJournalEntry() throws IOException {
        URL url = new URL(ENDPOINT);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json; utf-8");
        conn.setRequestProperty("Accept", "application/json");
        conn.setDoOutput(true);

        JournalEntry requestJson = new JournalEntry();
        requestJson.getUserPrompt();

        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = requestJson.getContent().toString().getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }
        return conn;
    }

    /**
     * Helper function to generate user friendly text
     * @param jsonResponse AI's response under the form of {@link JsonObject}
     * @return the parsed generated text
     */
    private static String parseGeneratedText(String jsonResponse) {
        JsonObject jsonObject = JsonParser.parseString(jsonResponse).getAsJsonObject();
        JsonArray candidates = jsonObject.getAsJsonArray("candidates");
        if (candidates != null && !candidates.isEmpty()) {
            JsonObject firstCandidate = candidates.get(0).getAsJsonObject();
            JsonObject content = firstCandidate.getAsJsonObject("content");
            JsonArray parts = content.getAsJsonArray("parts");
            if (parts != null && !parts.isEmpty()) {
                return parts.get(0).getAsJsonObject().get("text").getAsString();
            }
        }
        return "No response text available.";
    }

    public boolean getSuggestionText() {
    }
}
