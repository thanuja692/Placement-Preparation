//4. Count Words in a Sentence
//Write a Java program to count the number of words in a sentence.
//Example:
//Input: I love Java
//Output:
//3 words

package dsa;
import java.util.Scanner;
public class CountWords {

	public static void main(String[] args) {
   Scanner sc= new Scanner(System.in);
   System.out.println("enter the sentence");
   String sentence=sc.nextLine();
   System.out.println("the senetence is " + sentence);
   String[] words=sentence.split(" ");
   System.out.println(words.length + " words");
   sc.close();
	}

}
