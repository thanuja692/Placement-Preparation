//Write a method to check whether a number is palindrome or not.

package Methods;

public class Palindrome {
public static boolean palindrome(int num) {
	int original=num;
	int rev=0;
	while(num!=0) {
		int digit=num%10;
		rev=rev*10+digit;
		num=num/10;
		}
	if(original==rev) {
		return true;
	}
	else {
		return false;
	}
	}
	public static void main(String[] args) {
        boolean result=palindrome(121);
        System.out.println(result);
	}

}
