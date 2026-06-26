//7. Remove Spaces from String
//
//Write a Java program to remove all spaces from a string.
//
//Example:
//
//Input: I love Java
//
//Output:
//IloveJava



package dsa;
import java.util.Scanner;
import java.util.Arrays;
public class AnagramChecker {

	public static void main(String[] args) {
   Scanner sc= new Scanner(System.in);
   System.out.println("enter the first word");
   String word1=sc.next();
   System.out.println("enter the second word");
   String word2=sc.next();
   System.out.println(word1);
   System.out.println(word2);
   word1=word1.toLowerCase();
   word2=word2.toLowerCase();
   if(word1.length()!=word2.length()) {
	   System.out.println("these are not anagrams");
   }
   char Array1[]=word1.toCharArray();
   char Array2[]=word2.toCharArray();
   Arrays.sort(Array1);
   Arrays.sort(Array2);
   if(Arrays.equals(Array1,Array2)) {
	   System.out.println("These are Anagrams");
   }
   else {
	   System.out.println("These are not Anagrams");
   }
   sc.close();
   }

}
