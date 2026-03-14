package javaPSTJ;
import java.util.Scanner;

public class Removingofvolwelsanddigits {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of String: ");
        String s = sc.nextLine();
        String s1 = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // Skip vowels and digits
            if ("aeiouAEIOU".indexOf(ch) != -1 || Character.isDigit(ch)) {
                continue;
            }

            s1 += ch;
        }

        System.out.println(s1);
        sc.close();
    }
}
                                 


