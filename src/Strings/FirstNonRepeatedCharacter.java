package Strings;
import java.util.Scanner;
public class FirstNonRepeatedCharacter {

	public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the word");
        String word= sc.next();
        System.out.println("the word is " + word);
        word=word.toLowerCase();
        
        for(int i=0;i<word.length();i++) {
        	char ch= word.charAt(i);
        	int count=0;
        	for(int j=0;j<word.length();j++) {
        		if(word.charAt(j)==ch) {
        			count++;
        		}
        	}
        	if(count==1) {
        		System.out.println("the first non repeated character is " + ch);
        		break;
        	}
        }
           sc.close();
	}

}
