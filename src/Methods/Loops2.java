// Write a Java program with a method:
//
// public static void printEvenNumbers()
//
// Task:
// Print even numbers from 1 to 20 using a for loop inside the method.
//
// In main():
// - Call the method
//
// Expected Output:
// 2
// 4
// 6
// 8
// 10
// 12
// 14
// 16
// 18
// 20
package Methods;

public class Loops2 {
  public static void printEvenNumbers() {
	  for(int i=1;i<=20;i++) {
		  if(i%2==0) {
		  System.out.println(i);
	  }
	  }
  }
	public static void main(String[] args) {
        printEvenNumbers();
	}

}
