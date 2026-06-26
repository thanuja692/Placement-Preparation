package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class DeleteTheElementAtLastPosition {

	public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("enter the size of the array");
      int size=sc.nextInt();
      System.out.println("the size of the array is " + size);
      int[] array = new int[size];
      System.out.println("enter the elements into the array");
      for(int i=0;i<size;i++) {
    	  System.out.println("enter the element at the index "+i+":");
    	  array[i]=sc.nextInt();
      }
      System.out.println("the array is " + Arrays.toString(array));
      int delete=array[size-1];
      System.out.println("the deleted element is " + delete);
      int[] updatedArray=new int[size-1];
      for(int i=0;i<size-1;i++) {
    	  updatedArray[i]=array[i];
      }
      System.out.println("the updated Array is " + Arrays.toString(updatedArray));
      sc.close();
	}

}
