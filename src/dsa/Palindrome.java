//2. Check Palindrome String
//
//Write a Java program to check whether a string is palindrome or not.
//
//Example:
//
//Input: madam
//
//Output:
//Palindrome



package dsa;
import java.util.Scanner;
public class Palindrome {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the word");
		String word=sc.next();
		System.out.println("The word is " + word);
		String palindrome="";
		for(int i=word.length()-1;i>=0;i--) {
			palindrome+=word.charAt(i);
			
		}
		if(palindrome.equals(word)) {
			System.out.println("this is a palindrome");
		}
		else {
			System.out.println("this is not a palindrome");
		}
		sc.close();
	}

}
