//Write a program that:
//
//Reads two integers from the user (x and y).
//
//Prints the result of dividing x by y and the remainder (modulus) of the division.
//
//Handle the case where y is zero with an error message instead of crashing.

package javaprogramming;
import java.util.Scanner;

public class DivisionOfTwoNumbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of x");
		int x= sc.nextInt();
		System.out.println("enter the value of y");
		int y= sc.nextInt();
		if(y!=0) {
			System.out.println(x+"/"+y+"="+(x/y));
			System.out.println(x+"%"+y+"="+(x%y));
		}
		else {
			System.out.println("the value of y is zero division operation not perform");
			
		}
sc.close();
	}

}
