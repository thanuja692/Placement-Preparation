package Strings;
import java.util.Scanner;

public class CountAlphabetsDigitsSpecialCharacters {

	public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter the string");
       String word=sc.next();
       System.out.println("the string is " + word);
       word=word.toUpperCase();
       int alphabetCount=0;
       int digitCount=0;
       int specialCharacterCount=0;
       for(int i=0;i<word.length();i++) {
    	   char ch= word.charAt(i);
    	   if(ch>='A'&&ch<='Z') {
    		   alphabetCount++;
    	   }
    	   else if (ch>='0'&&ch<='9') {
    		   digitCount++;
    	   }
    	   else {
    		   specialCharacterCount++;
    	   }
       }
       System.out.println("the alphabets in the string is " + alphabetCount);
             System.out.println("the digits in the string is " + digitCount);
System.out.println("the special characters in the string is " + specialCharacterCount);
sc.close();


	}

}
