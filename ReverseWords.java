
package String_Exercise.pdf;
import java.util.Scanner;

public class ReverseWords {
    
    public static String reverseWordsInSentence(String sentence) {
        String[] words = sentence.split(" ");
        StringBuilder reversedSentence = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            reversedSentence.append(words[i]);
            if (i != 0) {
                reversedSentence.append(" ");
            }
        }
        
        return reversedSentence.toString();
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a sentence: ");
            String input = scanner.nextLine();
            String output = reverseWordsInSentence(input);
            System.out.println("Reversed Sentence: " + output);
        }
    }
}

