//Write a program that prompts for two numbers and:
//Uses the ternary (?:) operator to check  each number is positive, negative, or zero.if
//Prints appropriate messages like “A is positive” or “B is not positive”.
//Also use the ternary operator to determine if both are positive. 

package javaprogramming;
import java.util.Scanner;
public class TerinaryOperator {
public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of A");
		int A = sc.nextInt();
		System.out.println("enter the value of B");
		int B = sc.nextInt();
		String resultA = (A>0)?"A is Positve":(A<0)?"A is negetive":"A is zero";
		String resultB = (B>0)?"B is Positve":(B<0)?"B is negetive":"B is zero";
		System.out.println(resultA);
		System.out.println(resultB);
		String BothOutput=(A>0&&B>0)?"Both are Positive":"Both are Negetive";
		System.out.println(BothOutput);
		sc.close();
	}

}
