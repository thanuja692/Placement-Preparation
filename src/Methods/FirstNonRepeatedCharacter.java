//Find the first non-repeated character in a string

package Methods;

public class FirstNonRepeatedCharacter {
public static char nonRepeated(String word) {
	word=word.toLowerCase();
	
	for(int i=0;i<word.length();i++) {
		char  ch=word.charAt(i);
		int count=0;
		
		for(int j=0;j<word.length();j++) {
			if(word.charAt(j)==ch) {
				count++;
			}
			
			}
		if(count==1) {
			return ch;
		}
	}
		return '\0';
	}
		

		
	

	public static void main(String[] args) {
       char result=nonRepeated("programming");
       System.out.println(result);
	}

}
