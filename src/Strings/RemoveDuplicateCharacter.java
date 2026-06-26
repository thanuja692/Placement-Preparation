package Strings;
import java.util.Scanner;
public class RemoveDuplicateCharacter {

	public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the word");
        String word= sc.next();
        System.out.println("the word is " + word);
        for(int i=0;i<word.length();i++) {
            boolean alreadyCount=false;

        	char ch = word.charAt(i);
        	
        	for(int j=0;j<i;j++) {
        		if(word.charAt(j)==ch) {
        			alreadyCount=true;
        			break;
        			}
        		
        	}
        	if(!alreadyCount) {
    			System.out.print(ch);
    		}
        }
        sc.close();
        
	}

}
