//10. Masking Digits Using Modulus & Division
//Write a program that:
//Reads a positive integer with multiple digits.
//Uses % and / operators repeatedly to extract and print each digit on a new line (e.g., last digit first).
//This combines arithmetic with modulus and division. 
//
package javaprogramming;
import java.util.Scanner;
public class Masking {
public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of number");
        int number = sc.nextInt();
        while(number>0) {
        	 int digit=number%10;
        	System.out.println(digit);
        	number=number/10;
        }
        sc.close();
   
	}
    
}
