//6. Find Frequency of Characters
//
//Write a Java program to count frequency of each character in a string.
//
//Example:
//
//Input: hello
//
//Output:
//h = 1
//e = 1
//l = 2
//o = 1
//
//
package dsa;
import java.util.Scanner;
public class CountFrequency {

	public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
System.out.println("enter the word ");
String word=sc.next();
System.out.println("the word is " + word);

for(int i=0;i<word.length();i++) {
	char ch=word.charAt(i);
	int count=0;
	boolean alreadyCounted=false;
	for(int k=0;k<i;k++) {
		if(word.charAt(k)==ch) {
			alreadyCounted=true;
			break;
		}
	}
	if(alreadyCounted) {
		continue;
	}
	for(int j=0;j<word.length();j++) {
		if(word.charAt(j)==ch) {
			count++;
		}
	}
	System.out.println(ch + " = " + count);
}


sc.close();
	}

}
