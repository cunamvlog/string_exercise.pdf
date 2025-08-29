
package String_Exercise.pdf;
import java.text.Normalizer;
import java.util.Scanner;

public class CapitalizeProperName {

    public static String removeDiacritics(String name) {
        return Normalizer.normalize(name, Normalizer.Form.NFD)
                         .replaceAll("\\p{M}", "");
    }

    public static String capitalizeName(String name) {
        String[] words = name.trim().split("\\s+");
        
        String result = "";
        for (String word : words) {
            result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase() + " ";
        }
        return result.trim();
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Nhập tên: ");
            String input = scanner.nextLine();
            String noDiacriticsName = removeDiacritics(input);
            String output = capitalizeName(noDiacriticsName);
            System.out.println("Tên chuẩn hóa và bỏ dấu: " + output);
        }
    }
}

