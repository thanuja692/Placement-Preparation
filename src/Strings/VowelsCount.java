package Strings;
import java.util.Scanner;
public class VowelsCount {

	public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("enter the string");
      String word=sc.next();
      System.out.println("the word is " + word);
      
      int count=0;
      for(int i=0;i<=word.length()-1;i++) {
    	 char ch = word.charAt(i);
    	 if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
    		 count++;
    	 }
    	  

    	  

      }
      System.out.println("the vowels count in the word is " + count);

      sc.close();
	}
	

}
