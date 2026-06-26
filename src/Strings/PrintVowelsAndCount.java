package Strings;
import java.util.Scanner;
public class PrintVowelsAndCount {

	public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the word");
        String word=sc.next();
        word=word.toLowerCase();
        int vowelCount=0;
        int consonatCount=0;
        System.out.print("vowels:");
        for(int i=0;i<word.length();i++) {
        	char ch=word.charAt(i);
        	if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
        		vowelCount++;
        		 System.out.println(ch + " ");
        	}
        	else {
        		consonatCount++;
        	}
        	
        }
    	System.out.println("the vowels  count in the word is " + vowelCount);
    	System.out.println("The consonat count in the word is " + consonatCount);
    	sc.close();
	}

}
