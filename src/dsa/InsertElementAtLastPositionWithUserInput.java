package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class InsertElementAtLastPositionWithUserInput {

	public static void main(String[] args) {
          Scanner sc= new Scanner(System.in);
          System.out.println("Enter the Size of the Array");
          int size=sc.nextInt();
          System.out.println("The Size of the Array is " +size);
          int[] numbers=new int[size];
          System.out.println("enter the values of the array");
          for(int i=0;i<size;i++) {
        	  numbers[i]=sc.nextInt();
          }
          System.out.println("The Array is " + Arrays.toString(numbers));
          int[] newArray=new int[size+1];
         System.out.println("enter the value to insert at last position");
         int newNumber=sc.nextInt();
         newArray[size]=newNumber;
         for(int i=0;i<size;i++) {
        	 
        	 newArray[i]=numbers[i];
         }
         System.out.println("The updates Array is " + Arrays.toString(newArray));
         sc.close();
	}

}
