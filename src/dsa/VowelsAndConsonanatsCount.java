//3. Count Vowels and Consonants
//Write a Java program to count vowels and consonants in a string.
//Example:
//Input: apple
//Output:
//Vowels = 2
//Consonants = 3
package dsa;
import java.util.Scanner;
public class VowelsAndConsonanatsCount {

	public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter the word");
       String word=sc.next();
       System.out.println("the word is " + word);
       String vowels="aeiou";
       int vowelCount=0;
       int consonantCount=0;
       for(int i=0;i<word.length();i++) {
    	   char ch=word.charAt(i);
    	   if(vowels.indexOf(ch)!=-1) {
    		   vowelCount++;
    	   }
    	   else {
    		   consonantCount++;
    	   }
       }
       System.out.println("The count of vowels is " + vowelCount);
       System.out.println("The count of consonants is " + consonantCount);
       sc.close();
	
	
	}
	
	
	
}