//Write a Java program to print numbers from 1 to N.

package javaprogramming;
import java.util.Scanner;
public class Array1 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the value of n");
		int n= sc.nextInt();
		for(int i=1;i<=n;i++) {
		System.out.println(i);
		 
		}
		sc.close();
		

	}

}
