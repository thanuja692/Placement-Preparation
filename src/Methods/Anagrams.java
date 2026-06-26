//Check whether two strings are anagrams

package Methods;

import java.util.Arrays;

public class Anagrams {
public static boolean checkAnagrams(String word1, String word2) {
	word1=word1.toLowerCase();
	word2=word2.toLowerCase();
	if(word1.length()!=word2.length()) {
		return false;
	}
	else {
		char[] arr1=word1.toCharArray();
		char[] arr2=word2.toCharArray();
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		if(Arrays.equals(arr1,arr2)) {
			return true;
		}
		else {
			return false;
		}
		
	}
	
	
	
	}
	public static void main(String[] args) {
		boolean result=checkAnagrams("dog","boys");
		System.out.println(result);
	}

}
