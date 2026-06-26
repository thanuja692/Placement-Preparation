//Write a Java program that:
//
//Declares several integer variables and assigns values.
//
//Computes a complex expression combining addition, multiplication, modulus, and increments (like a + ++b * c % d).
//
//Prints each step so the user can see how operator precedence affects the result.
//This helps you understand how Java evaluates operators in order.


package javaprogramming;
import java.util.Scanner;

public class Precedence {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of a");
		int a = sc.nextInt();
		System.out.println("enter the value of b");
		int b= sc.nextInt();
		System.out.println("enter the value of c");
		int c = sc.nextInt();
		System.out.println("enter the value of d");
		int d= sc.nextInt();
		System.out.println("step:1");
		int step1 = ++b;
		System.out.println("the value of ++b is"+"="+(step1));
		System.out.println("step:2");
		int step2=step1*c;
		System.out.println("the value of step 1*c is"+"="+(step2));
		System.out.println("step:3");
		int step3=step2%d;
		System.out.println("the value of step 2%d is"+"="+(step3));
		System.out.println("step:4");
		int step4=step3+a;
		System.out.println("the total value(a + ++b * c % d) of "+"="+(step4));
		sc.close();
		

	}

}
