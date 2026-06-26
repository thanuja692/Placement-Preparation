//Write a Java program to print multiplication table of a number.
package javaprogramming;
import java.util.Scanner;
public class multiplicationOfArrayValues {
public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     System.out.println("enter the value of n");
     int n= sc.nextInt();
     
     for(int i=1;i<=n;i++) {
    	 
    	 System.out.println(n*i);
     }
     
     sc.close();
	}

}
