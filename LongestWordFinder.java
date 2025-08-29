/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package String_Exercise.pdf;
import java.util.Scanner;

public class LongestWordFinder {
    public static String findLongestWord(String sentence) {
        String[] words = sentence.split("\\s+");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập câu từ người dùng
        System.out.print("Nhập một câu: ");
        String input = scanner.nextLine();

        // Tìm từ dài nhất và in kết quả
        System.out.println("Longest word: " + findLongestWord(input));

        scanner.close();
    }
}
