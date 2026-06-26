//Write a method to find the GCD of two numbers and return it.

package Methods;

public class GCD {
public static int gcd(int a,int b) {
	int gcd=1;
	int min;
	if(a<b) {
		min=a;
	}
	else {
		min=b;
	}
for(int i=1;i<=min;i++) {
		if(a%i==0&&b%i==0) {
			gcd=i;
		}
	}
	return gcd;
}
	public static void main(String[] args) {
      int result=gcd(12,34);
      System.out.println(result);
	}

}
