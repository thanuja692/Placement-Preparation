//Remove duplicate characters from a string

package Methods;

public class RemoveDuplicateCharacters {
public static String removeDuplicate(String word) {
	word=word.toLowerCase();
	String result=" ";
	for(int i=0;i<word.length();i++) {
		boolean alreadyCount=false;
		char ch= word.charAt(i);
		for(int j=0;j<i;j++) {
			if(word.charAt(j)==ch) {
				alreadyCount=true;
				break;
			}
			
		}
		if(!alreadyCount) {
		result+=ch;
		}

	}
	return result;
	}
	public static void main(String[] args) {
          String result=removeDuplicate("hello");
          System.out.println(result);
	} 

}
