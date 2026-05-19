package com.String;

public class String_methods {
    public static void main(String[] args) {
        // Original string
        String str = "   Hello,Java World! java  ";

        // Length of the string
        int length = str.length();
        System.out.println("Length: " + length);//

        // Trim whitespace
        String trimmed = str.trim();
     
        int length1 = trimmed.length();
        System.out.println("Length1: " + length1);
        // Convert to uppercase
        String upper = trimmed.toUpperCase();
        System.out.println("Uppercase: " + upper);

        // Convert to lowercase
        String lower = trimmed.toLowerCase();
        System.out.println("Lowercase: " + lower);

        // Check if string contains a substring
        boolean containsJava = trimmed.contains("Java");
        System.out.println("Contains 'Java': " + containsJava);

        // Check if string starts with or ends with specific text
        boolean startsWithHello = trimmed.startsWith("Hello");
        boolean endsWithWorld = trimmed.endsWith("World!");
        System.out.println("Starts with 'Hello': " + startsWithHello);
        System.out.println("Ends with 'World!': " + endsWithWorld);

        // Find the position of a character or substring
        int indexOfJava = trimmed.indexOf("Java");
        int lastIndexOfO = trimmed.lastIndexOf('o');
        System.out.println("Index of 'Java': " + indexOfJava);
        System.out.println("Last index of 'o': " + lastIndexOfO);

        // Replace characters or substrings
        String replaced = trimmed.replace("Java", "Python");
        System.out.println("Replaced: " + replaced);

        // Extract a substring
        String substring = trimmed.substring(7,6); // Extract "Java"
        System.out.println("Substring: " + substring);

        // Split the string
        String[] words = trimmed.split(",");
        System.out.println("Words:");
        for (String word : words) {
            System.out.println(word); 
        }

       

        // Concatenate strings
        String concatenated = trimmed.concat("           Let's code.");
        System.out.println("Concatenated: " + concatenated);

        // Character at a specific index
        char charAt = trimmed.charAt(9); // 'J'
        System.out.println("Character at index 9: " + charAt);

        // Check if string is empty
        boolean isEmpty = trimmed.isEmpty();
        System.out.println("Is Empty: " + isEmpty);


    }
}