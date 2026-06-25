package com.string.demo;

import java.util.Scanner;

public class StringProgram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== String Operations Menu =====");
            System.out.println("1. Extract Substring");
            System.out.println("2. Split a Sentence");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            // Validate choice input
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
                choice = -1;
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ========== Extract Substring ==========
                case 1:
                    System.out.print("\nEnter a string: ");
                    String str = sc.nextLine();

                    if (str.isEmpty()) {
                        System.out.println("String cannot be empty!");
                        break;
                    }

                    System.out.println("String length: " + str.length());
                    System.out.print("Enter starting index (0 to " + (str.length() - 1) + "): ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid! Enter a number.");
                        sc.next();
                        break;
                    }
                    int start = sc.nextInt();

                    System.out.print("Enter ending index (1 to " + str.length() + "): ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid! Enter a number.");
                        sc.next();
                        break;
                    }
                    int end = sc.nextInt();
                    sc.nextLine();

                    if (start < 0 || end > str.length() || start >= end) {
                        System.out.println("Invalid range!");
                        System.out.println("  Start must be >= 0");
                        System.out.println("  End must be <= " + str.length());
                        System.out.println("  Start must be less than End");
                    } else {
                        System.out.println("Extracted Substring: " + str.substring(start, end));
                    }
                    break;

                // ========== Split a Sentence ==========
                case 2:
                    System.out.print("\nEnter a sentence: ");
                    String sentence = sc.nextLine();

                    if (sentence.isEmpty()) {
                        System.out.println("Sentence cannot be empty!");
                        break;
                    }

                    String[] words = sentence.split(" ");
                    System.out.println("Total words: " + words.length);
                    System.out.println("Words are:");
                    for (int i = 0; i < words.length; i++) {
                        System.out.println("  Word " + (i + 1) + ": " + words[i]);
                    }
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Enter 0, 1 or 2.");
            }

        } while (choice != 0);

        sc.close();
    }
}