//9. Determine Leap Year Using Logical Operators
//Write a program that:
//Reads a year (int).
//Uses logical operators (&&, ||) to check if it is a leap year
//(divisible by 4 and not by 100, or divisible by 400).
//Prints whether it is or is not a leap year. 
//GeeksforGeeks
package javaprogramming;
import java.util.Scanner;
public class LeapYear {
public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the year");
		int year= sc.nextInt();
		if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
		    System.out.println("Leap Year");
		} else {
		    System.out.println("Not a Leap Year");
		}
sc.close();
	}

}
