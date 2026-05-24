package com.day3proj2.services;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggerService {
    public static void logError(String message) {

        try (FileWriter writer = new FileWriter("error.log", true)) {

            writer.write(LocalDateTime.now()
                    + " : "
                    + message
                    + "\n");

        } catch (IOException e) {
            System.out.println("Error writing log file.");
        }
    }
}