//Write a Java program that:
//
//Prompts the user to enter an integer x.
//
//Calculates the sum of x and its square (x * x).
//
//Prints the result.




package javaprogramming;
import java.util.Scanner;

public class SumOfTwoNumbers {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
		System.out.println("enter the number a");
		 int x=sc.nextInt();
		 int result =x+(x*x);
		System.out.println("the sum of two numbers is "+result);
		 
		 sc.close();
		 
		 
		

	}

}
