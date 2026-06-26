//Even or Odd Checker
//Write a program that:
//Reads an integer number.
//Uses the % operator to determine if it’s even or odd.
//Prints “Even” or “Odd”. (Hint: N % 2) 
//
package javaprogramming;
import java.util.Scanner;
public class EvenOddChecker {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.println("enter the value ");
	int num=sc.nextInt();
	if(num%2==0) {
		System.out.println("the given number is even"+num);
	}
	else {
		System.out.println("the given number  is odd"+num);
	}
	sc.close();
		

	}

}
