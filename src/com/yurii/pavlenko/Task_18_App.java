package com.yurii.pavlenko;

/**
 * Task 18: Converting string-based year to an integer.
 * Demonstrates explicit parsing for numeric operations.
 */
public class Task_18_App {
    public static void main(String[] args) {
        // 1. Create a String variable containing the year
        String filmYearStr = "1999";

        // 2. Parse the string into an integer (Clean Code approach)
        int filmYear = Integer.parseInt(filmYearStr);

        // 3. Output the result to the screen
        System.out.println("Extracted film year: " + filmYear);
    }
}