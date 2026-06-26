//Write a method to count vowels in a string and return the count.

package Methods;

public class VowelsCount {
public static int countVowels(String word) {
	int count=0;
	 word=word.toLowerCase();
	for(int i=0;i<word.length();i++) {
		char ch=word.charAt(i);
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
			count++;
		}
	}
	return count;
	
	
	
}
	public static void main(String[] args) {
       int result=countVowels("educations");
       System.out.println(result);
	}

}
