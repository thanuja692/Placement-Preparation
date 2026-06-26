//Write a method to reverse a string and return the reversed string.
package Methods;

public class ReverseString {
        public static String reverseString(String word) {
        	word=word.toLowerCase();
        	String reverse=" ";
        	for(int i=word.length()-1;i>=0;i--) {
        		char ch=word.charAt(i);
        		reverse+=ch;
//        		System.out.println(word);
        	}
        	return reverse;
        }
	public static void main(String[] args) {
        String result=reverseString("hello");
        System.out.println(result);
	}

}
