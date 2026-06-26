package JustPractice;
import java.util.Scanner;
import java.util.Arrays;
public class VowelsConsonantsCount {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the sentence");
		String sentence=sc.nextLine();
		System.out.println("the sentence is " + sentence);
		sentence=sentence.toLowerCase();
		String vowels="aeiou";
		int vowelCount=0;
		int consonantCount=0;
		for(int i=0;i<sentence.length();i++) {
			char ch=sentence.charAt(i);
//			char Array1=ch.charArray(ch);
//			Arrays.toLowercase(ch);
			if(vowels.indexOf(ch)!=-1 && ch!=' ') {
				vowelCount++;
			}
			else {
				consonantCount++;
			}
		}
		System.out.println("the vowels in the sentence is " + vowelCount);
		System.out.println("the consonats in the sentence is "+ consonantCount);
		sc.close();
	}

}
