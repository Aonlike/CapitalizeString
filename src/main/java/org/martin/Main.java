package org.martin;

public class Main {

    public static String capitalize(String text) {

        String[] words = text.split(" ");

        StringBuffer result = new StringBuffer();

        for (int count = 0; count < words.length; count++) {
            String word = words[count];

            if (word.isEmpty()) {
                result.append(" ");
                continue;
            }

            char firstLetter = Character.toUpperCase(word.charAt(0));
            String restOfWord = "";

            if (word.length() > 1) {
                restOfWord = word.substring(1);
            }

            result.append(firstLetter);
            result.append(restOfWord);
            
            if (count < words.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String input = "this is a tree";
    }
}