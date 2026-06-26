//    Check whether two strings are anagrams  
package JustPractice;
import java.util.Arrays;
import java.util.Scanner;
public class Practice{
	public static void main(String args[]) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the first word");
		String word1=sc.nextLine();
		System.out.println("enter the second word");
		String word2=sc.nextLine();
		word1=word1.toLowerCase();
		word2=word2.toLowerCase();
		if(word1.length()!=word2.length()) {
			System.out.println("these are not anagrams");
			
		}
		else {
			char[] arr1=word1.toCharArray();
			char[] arr2=word2.toCharArray();
			Arrays.sort(arr1);
			Arrays.sort(arr2);
			if(Arrays.equals(arr1, arr2)) {
				System.out.println("these are anagrams");
			}
			else {
				System.out.println("these are not anagrams");
			}
			
		}
		sc.close();
	}
}