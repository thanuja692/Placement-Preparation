//1. Reverse a String
//
//Write a Java program to reverse a string.
//
//Example:
//
//Input: hello
//
//Output:
//olleh


package dsa;
import java.util.Scanner;
public class ReverseAnArray {

	public static void main(String[] args) {
          Scanner sc= new Scanner(System.in);
          System.out.println("enter the string to reverse");
           String  word=sc.next(); 
            System.out.println("the word is " + word);
            String reverse="";
            for(int i=word.length()-1;i>=0;i--) {
            	reverse+=word.charAt(i);
            }
            System.out.println("The reversed string is " + reverse);
            sc.close();
	}

}
