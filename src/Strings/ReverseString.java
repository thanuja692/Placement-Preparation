package Strings;
import java.util.Scanner;
public class ReverseString {

	public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         System.out.println("enter the string");
         String word=sc.next();
         System.out.println("the string is " + word);
         String reverse="";
         for(int i=word.length()-1;i>=0;i--) {
        	 reverse+=word.charAt(i);
         }
         System.out.print("The reverse string is " + reverse);
         sc.close();
         
	}

}
