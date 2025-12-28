package com.airtibe.learntrack.util;

import java.util.Scanner;

public class InputValidator {
    static Scanner scanner = new Scanner(System.in);
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. " + prompt);
            scanner.next();
        }
        return scanner.nextInt();
    }

    public static void closeInput(){
        scanner.close();
    }
}
