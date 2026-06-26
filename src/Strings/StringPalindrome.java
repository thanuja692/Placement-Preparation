package Strings;
import java.util.Scanner;
public class StringPalindrome {

	public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter the string");
       String word=sc.next();
       System.out.println("the string is " + word);
       int left=0;
       int right=word.length()-1;
       boolean palindrome=true;
       while(left<right) {
    	   if(word.charAt(left)!=word.charAt(right)) {
    		   palindrome=false;
    		   break;
    	   }
    	   left++;
    	   right--;
       }
       if(palindrome) {
    	   System.out.println("the string is palindrome");
       }
       else {
    	   System.out.println("the string is not a palindrome");
       }
       
       sc.close();
	}

}
