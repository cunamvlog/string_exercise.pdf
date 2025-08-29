/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package String_Exercise.pdf;

import java.util.Scanner;

public class AcronymCreator {
    public static String createAcronym(String phrase) {
        String[] words = phrase.trim().split("\\s+");
        String acronym = "";
        for (String word : words) {
            acronym += Character.toUpperCase(word.charAt(0));
        }
        return acronym;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Nhập một cụm từ: ");
            String input = scanner.nextLine();
            System.out.println("Acronym: " + createAcronym(input));
        }
    }
}
