package com.pluralsight;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FullNameParser {

    // Creating the scanner at the class level
    static Scanner userInput = new Scanner (System.in);

    // Regex to find one or more digits or one or more horizontal whitespace
    static String name ="^[A-Za-z](?:[A-Za-z -]*[A-Za-z])?$";

    // Compile the regular expression
    static Pattern pattern = Pattern.compile(name);

    public static void main(String[] args) {

        boolean validated = false;

        String input = "";

        while (!validated) {

            System.out.printf("Please enter your name: ");

            input = userInput.nextLine();

            if (isValidInput(input)) {
                String[] parsedName = parseName(input);

                if (parsedName.length == 3) {

                    validated = true;
                    System.out.println("First name: " + parsedName[0]);
                    System.out.println("Middle name: " + parsedName[1].toUpperCase().charAt(0) + ". ");
                    System.out.println("Last name: " + parsedName[2]);

                } else if (parsedName.length == 2) {

                    validated = true;
                    System.out.println("First name: " + parsedName[0]);
                    System.out.println("Middle name: (none)");
                    System.out.println("Last name: " + parsedName[1]);

                } else {
                    System.out.println("Enter name in a valid format (FirstName LastName or FirstName MiddleName LastName)");

                }

            } else {

                System.out.println("Invalid entry, input cannot be empty, have numbers or special characters.");

            }

        }

    }

    // Check if the input string is valid (no white space or numbers)
    public static boolean isValidInput(String input) {
        Matcher matcher = pattern.matcher(input);

        if (matcher.find()) {
            return true;
        } else {
            return false;
        }

    }

    public static String[] parseName(String input) {

        String name = input.trim();

        String[] parsedName = name.split(" ");

        return parsedName;

    }

}
