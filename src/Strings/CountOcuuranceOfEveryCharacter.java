package Strings;
import java.util.Scanner;

public class CountOcuuranceOfEveryCharacter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the word");
        String word = sc.next();
        System.out.println("the word is " + word);

        for (int i = 0; i < word.length(); i++) {

            char ch = word.charAt(i);

            boolean alreadyCounted = false;

            // Check if character appeared before
            for (int k = 0; k < i; k++) {
                if (word.charAt(k) == ch) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (alreadyCounted) {
                continue;
            }

            int count = 0;

            // Count occurrences
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == ch) {
                    count++;
                }
            }

            System.out.println(ch + " = " + count);
        }

        sc.close();
    }
}