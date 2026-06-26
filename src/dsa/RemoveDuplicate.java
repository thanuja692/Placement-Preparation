//9. Find Duplicate Characters in a String
//Write a Java program to find duplicate characters in a string.
//Example:
//Input: programming
//Output:
//r
//g
//m
//




package dsa;
import java.util.Scanner;
public class RemoveDuplicate {

	public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter the word");
       String word=sc.next();
       System.out.println("the word is " + word);
       for(int i=0;i<word.length();i++) {
    	   char ch=word.charAt(i);
    	  int count=0;
    	  boolean alreadyChecked=false;
    	  for(int k=0;k<i;k++) {
    		  if(word.charAt(k)==ch) {
    			  alreadyChecked=true;
    			  break;
    		  }
    	  }
    		  if(alreadyChecked) {
    			  continue;
    		  }
    		  for(int j=0;j<word.length();j++) {
    			  if(word.charAt(j)==ch) {
    				  count++;
    			  }
    		  }
    		  
    		  if(count>1) {
    	    	   System.out.println(ch);
    	       }
       }
      
       sc.close();
	}

}
