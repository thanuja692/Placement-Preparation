//8. Swap Two Numbers Without a Temp Variable
//Create a program that:
//Reads two integers.
//Swaps their values using only arithmetic operators (+, -, *, /) — no third variable.
//Prints the swapped values
package javaprogramming;
import java.util.Scanner;
public class SwapTwoNumbers {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of a");
		int a = sc.nextInt();
		System.out.println("enter the value of b");
		int b = sc.nextInt();
		System.out.println("the a value before swapping is "+a);
		System.out.println("the b value before swapping is"+b);
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("the a value after swapping is"+a);
		System.out.println("the b value ahter swapping is "+b);
		sc.close();
		
		
	}

}
