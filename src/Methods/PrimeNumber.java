//Write a method to check whether a number is prime or not and return true or false.

package Methods;

public class PrimeNumber {
 public static boolean primeNumber(int num) {
	 if (num<=1) {
		 return false;
	 }
	 else {
		 for(int i=2;i<=num-1;i++) {
			 if(num%i==0) {
				 return false;
			 }
			
		 }
	 }
	 return true;
 }
	public static void main(String[] args) {
      boolean result=primeNumber(25);
      System.out.println(result);
	}

}
