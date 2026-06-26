//Write a method to count the number of digits in a number.

package Methods;

public class CountDigits {
public static int countDigits(int num) {
	int count=0;
	if(num==0) {
		return 1;
	}
	while(num!=0) {
		
		num=num/10;
		
			count++;
		
	}
	return count;
}
	public static void main(String[] args) {
  int result=countDigits(00);
  System.out.println(result);
	}

}
