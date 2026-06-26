//10. Search Missing Element
//
//Array contains numbers from 1 to n with one number missing.
//Find the missing number.
//
//Example:
//1 to n series with one missing element
//Array: 1 2 3 5
//
//Output:
//Missing number is 4



package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class SerialMissingNumber {

	public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
System.out.println("enter the size of the array ");
int size= sc.nextInt();
System.out.println("the size of the array is " + size);
int[] array=new int[size];
System.out.println("enter the elements into the array");
for(int i=0;i<size;i++) {
	System.out.println("enter the element at the index " + i + " is : ");
	array[i]=sc.nextInt();
}
Arrays.sort(array);
System.out.println("the elements in the array is " + Arrays.toString(array));

int actualSum=0;
for(int j=0;j<size;j++) {
	actualSum+=array[j];
}
//System.out.println("the actual sum is " + actualSum);
int n=size+1;
int expectedSum=(n*(n+1))/2;
int missingNumber=expectedSum-actualSum;
System.out.println("the missing element is " + missingNumber);
sc.close();
	}
	

}
