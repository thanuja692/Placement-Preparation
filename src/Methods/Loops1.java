// Write a Java program with a method:
//
// public static void printNumbers()
//
// Task:
// Print numbers from 1 to 10 using a for loop inside the method.
//
// In main():
// - Call the method
//
// Expected Output:
// 1
// 2
// 3
// 4
// 5
// 6
// 7
// 8
// 9
// 10
package Methods;

public class Loops1 {
     public static  void  printNumbers(int num) {
    	 for(int i=1;i<=num;i++) {
    		 System.out.println(i);
    	 }
     }
     
	public static void main(String[] args) {
           printNumbers(10);
           
	}

}
