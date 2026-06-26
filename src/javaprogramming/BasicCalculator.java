//6. Basic Calculator with Operators
//Build a program that:
//Reads two numbers and an operator character (+, -, *, /, %) from the user.
//Performs the corresponding calculation using arithmetic operators.
//Handles invalid operators and division by zero gracefully.
package javaprogramming;
import java.util.Scanner;
public class BasicCalculator {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of a");
		int a = sc.nextInt();
		System.out.println("enter the value of b");
		int b = sc.nextInt();
		System.out.println("the addition of two numbers is"+(a+b));
		System.out.println("the subtraction of two numbers is"+(a-b));
		System.out.println("the multiplication of two numbers is"+(a*b));
		if(b!=0) {
			System.out.println("the division of two numbers is"+(a/b));
			System.out.println("the modulus of two numbers is"+(a%b));
		}
		else {
			System.out.println("the division is not performed because the value of b is zero");
		}
		
		
sc.close();
	}

}
