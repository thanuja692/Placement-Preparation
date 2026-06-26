package Strings;
import java.util.Scanner;

public class FrequencyOfCharacter {

	public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("enter the word");
      String word=sc.nextLine();
      System.out.println("the word is " + word);
      System.out.println("enter the element you want to count");
      String character=sc.nextLine();
      System.out.println("the count letter is " + character);
      word=word.toLowerCase();
      int count=0;
      character=character.toLowerCase();
      char target=character.charAt(0);
      
      for(int i=0;i<word.length();i++) {
    	  char ch=word.charAt(i);
    	  if(ch==target) {
    		  count++;
    	  }
      }
      System.out.println("The letter " + character + " is appeared in the word is " + count);
      sc.close();
	}

}
