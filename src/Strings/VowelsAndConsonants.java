package Strings;
import java.util.Scanner;
public class VowelsAndConsonants {

	public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         System.out.println("enter the word");
         String word=sc.next();
         System.out.println("the word is " + word);
         int vowelCount=0;
         int consonatCount=0;
         word=word.toLowerCase();
         for(int i=0;i<word.length();i++) {
        	 char ch = word.charAt(i);
        	 if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
        		 vowelCount++;
        	 }
        	 else {
        		 consonatCount++;
        	 }
         }
         System.out.println("the vowels count in the word is  " + vowelCount);
         System.out.println("the consonat in the word is " + consonatCount);
         sc.close();
	}

}
