package Strings;
import java.util.Scanner;
import java.util.Arrays;
public class Anagram {

	public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         System.out.println("enter the first word");
         String firstword=sc.next();
         System.out.println("enter the second word");
         String secondword=sc.next();
         System.out.println("the first word is " + firstword);
         System.out.println("the second word is " + secondword);
         firstword=firstword.toLowerCase();
         secondword=secondword.toLowerCase();
         if(firstword.length()!=secondword.length()) {
        	 System.out.println("the words are not anagrams");
         }
         else {
        	 char[] arr1=firstword.toCharArray();
        	 char[] arr2=secondword.toCharArray();
        	 Arrays.sort(arr1);
        	 Arrays.sort(arr2);
        	 if(Arrays.equals(arr1, arr2)) {
        		 System.out.println("the words are anagrams");
        	 }
        	 else {
        		 System.out.println("not anagram");
        	 }
        	 
        	 
        	 
         }
         
         sc.close();
         
	}

}
