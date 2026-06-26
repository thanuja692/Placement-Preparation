package Patterns;
import java.util.Scanner;

public class DiamondPattern {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the triangle");
        int size = sc.nextInt();

        System.out.println("The size of the triangle is " + size);

        // Upper Pyramid
        for(int i = 1; i <= size; i++) {

            for(int j = 1; j <= size - i; j++) {
                System.out.print(" ");
            }

            for(int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower Pyramid
        for(int i = size - 1; i >= 1; i--) {

            for(int j = 1; j <= size - i; j++) {
                System.out.print(" ");
            }

            for(int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }

            System.out.println();
        }

        sc.close();
    }
}