//Write a method to find the greatest of three numbers and return it.


package Methods;

public class GreatestThreeNumbers {
public static int greatestNumber(int a,int b,int c) {
	if(a>=b&&a>=c) {
		return a;
	}
	else if(b>=a&&b>=c) {
		return b;
	}
	else {
		return c;
	}
	}
	public static void main(String[] args) {
      int result=greatestNumber(12,34,25);
      System.out.println(result);
	}

}
