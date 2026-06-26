// Write a Java program with a method:
//
// public static int findSum(int n)
//
// Task:
// Find and return the sum of numbers from 1 to n using a for loop inside the method.
//
// In main():
// - Call the method with: findSum(5);
// - Store the returned value in an int variable
// - Print the result
//
// Expected Output:
// 15

package Methods;

public class Loops3 {
public static int findSum(int n) {
	int sum=0;
	for(int i=1;i<=n;i++) {
		
		sum+=i;
	}
	return sum;
}
	public static void main(String[] args) {
        int result=findSum(5);
        System.out.println(result);
	}

}
