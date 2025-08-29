/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package String_Exercise.pdf;
import java.util.Scanner;

public class NumberFormatter {
    public static String formatNumber(String number) {
        StringBuilder sb = new StringBuilder(number);
        for (int i = sb.length() - 3; i > 0; i -= 3) {
            sb.insert(i, ",");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một chuỗi số: ");
        String input = scanner.nextLine();
        System.out.println("Formatted: " + formatNumber(input));

        scanner.close();
    }
}

