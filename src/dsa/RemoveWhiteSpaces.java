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
//

package dsa;
import java.util.Scanner;
public class RemoveWhiteSpaces {

	public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
       System.out.println("enter the sentences");
       String sentence=sc.nextLine();
       System.out.println("the sentence is " + sentence);
       String result="";
       for(int i=0;i<sentence.length();i++) {
    	   char ch=sentence.charAt(i);
    	   if(ch!=' ') {
    		   result=result+ch;
    	   }
       }
       System.out.println("the result is " + result);
       sc.close();
	}

}
