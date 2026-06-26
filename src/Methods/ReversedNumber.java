//Write a method to reverse a number and return the reversed value.

package Methods;

public class ReversedNumber {
public static int reverseNumber(int num) {
	int temp=0;
	while(num!=0) {
		int digit=num%10;
		temp=temp*10+digit;
		num=num/10;
			
		
	}
	return temp;
}
	public static void main(String[] args) {
       int result=reverseNumber(123);
       System.out.println(result);
	}

}
