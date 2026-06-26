//2. Multiplication of Three Numbers
//
//Create a program that:
//
//Takes three integers as input.
//
//Multiplies them using arithmetic operators.
//
//Displays the result.


package javaprogramming;
import java.util.Scanner;

public class MultiplicationOfThreeNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of x");
		int x= sc.nextInt();
		System.out.println("enter the value of y");
		int y= sc.nextInt();
		System.out.println("enter the value of z");
		int z= sc.nextInt();
		int result = x*y*z;
		System.out.println("the result of three integers is "+result);
		sc.close();
		

	}

}
