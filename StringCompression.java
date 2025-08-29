
package String_Exercise.pdf;
import java.text.Normalizer;
import java.util.Scanner;

public class StringCompression {
    public static String removeDiacritics(String str) {
        return Normalizer.normalize(str, Normalizer.Form.NFD)
                         .replaceAll("\\p{M}", "");  
    }
    public static String compressString(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        StringBuilder compressedString = new StringBuilder();
        int count = 1;  
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                count++;
            } else {
                compressedString.append(str.charAt(i - 1)).append(count);
                count = 1; 
            }
        }
        compressedString.append(str.charAt(str.length() - 1)).append(count);

        return compressedString.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập chuỗi cần nén: ");
        String input = scanner.nextLine();
        String noDiacriticsString = removeDiacritics(input);
        String output = compressString(noDiacriticsString);
        System.out.println("Chuỗi nén và bỏ dấu: " + output);
        scanner.close();
    }
}
