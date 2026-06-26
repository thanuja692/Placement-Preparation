package Strings;
import java.util.Scanner;
public class RemoveSpaces {

	public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter the string");
       String word=sc.nextLine();
       System.out.println("the string is " + word);
       for(int i=0;i<word.length();i++) {
    	   char ch=word.charAt(i);
    	   if(ch!=' ') {
    		  System.out.print(ch);
    	   }
       }
       
       sc.close();
	}

}
