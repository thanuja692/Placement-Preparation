//5. Convert Lowercase to Uppercase
//
//Write a Java program to convert lowercase letters into uppercase letters.
//
//Example:
//
//Input: hello
//
//Output:
//HELLO
//



package dsa;
import java.util.Scanner;
public class ConvertLowercaseToUppercase {

	public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the word");
        String word=sc.next();
        System.out.println("the word is " + word);
        //String upper=word.toUpperCase()	;
       //System.out.println("the upper case word is " + upper);
        String lower=word.toLowerCase();
        System.out.println("the lower case word is " + lower);
        sc.close();
	
	}

}
