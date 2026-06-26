package Strings;
import java.util.Scanner;

public class CountUpperAndLowerCaseLetters {

	public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the word");
        String word=sc.next();
        System.out.println("the word is " + word);
        int upperCount=0;
        int lowerCount=0;
        
        for(int i=0;i<word.length();i++) {
        	char ch=word.charAt(i);
        	if(ch>='A'&&ch<='Z') {
        		upperCount++;
        		//System.out.print(ch + " ");
        	}
        	else {
        		lowerCount++;
        		//System.out.print(ch + " ");
        	}
        }
        System.out.println("the capital letters count in the word is " + upperCount);
        System.out.println("the small letters count in the word is " + lowerCount);
        sc.close();
        
	}

}
