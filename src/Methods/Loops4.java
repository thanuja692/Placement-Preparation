// Write a Java program with a method:
//
// public static int findFactorial(int n)
//
// Task:
// Find and return the factorial of n using a for loop inside the method.
//
// In main():
// - Call the method with: findFactorial(5);
// - Store the returned value in an int variable
// - Print the result
//
// Expected Output:
// 120
package Methods;

public class Loops4 {
public static int findFactorial(int n) {
	int fact=1;
	for(int i=1;i<=n;i++) {
		fact=fact*i;
	}
	return fact;
}
	public static void main(String[] args) {
      int result=findFactorial(5);
      System.out.println(result);
	}

}
