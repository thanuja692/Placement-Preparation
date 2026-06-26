//Write a Java program to print odd numbers from 1 to 100.
package javaprogramming;
import java.util.Scanner;
public class oddArrayValues {
public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the value of n");
		int n = sc.nextInt();
		if(n==0) {
			System.out.println("the value zero is not allowed");
		}
		else {
			for(int i=1;i<=n;i++) {
				if(i%2!=0) {
					System.out.println(i);
				}
			}
		}
		sc.close();

	}

}
