package com.yurii.pavlenko;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Utility for analyzing system logs with exception propagation.
 */
public class Solution {

    public static void main(String[] args) {
        try {
            // Attempting to analyze a non-existent log file
            analyzeSystemLog("non_existent_log.txt");
        } catch (IOException e) {
            // Handling the propagated exception with a descriptive message
            System.out.println("System error: A failure occurred while attempting to read the system log file. File read error.");
        }
    }

    /**
     * Simulates reading a system log file and propagates I/O exceptions.
     * @param logFileName name of the file to analyze
     * @throws IOException if an I/O error occurs
     */
    public static void analyzeSystemLog(String logFileName) throws IOException {
        // Attempt to create a BufferedReader for file reading
        BufferedReader reader = new BufferedReader(new FileReader(logFileName));

        // Closing the resource (simple implementation for education purposes)
        reader.close();
    }
}