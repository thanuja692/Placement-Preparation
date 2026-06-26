//Write a method to find the sum of digits of a number.

package Methods;

public class SumOfDigits {
public static int digitsSum(int num) {
	int sum=0;
	while(num!=0) {
		int digit=num%10;
		num=num/10;
		sum=sum+digit;
	}
	return sum;
	
}
	public static void main(String[] args) {
    int result=digitsSum(123);
    System.out.println(result);
	}

}
