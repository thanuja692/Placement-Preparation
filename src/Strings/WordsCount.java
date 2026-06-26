package Strings;
import java.util.Scanner;
public class WordsCount {

	public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     System.out.println("enter the sentence");
     String sentence=sc.nextLine();
     System.out.println("the sentence is " + sentence);
   
   int wordCount=1;
   for(int i=0;i<sentence.length();i++) {
	   char ch=sentence.charAt(i);
	   if(ch==' ') {
		   wordCount++;
	   }
   }
   System.out.println("the words in the sentence is " + wordCount);
     sc.close();
	}

}
