package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class DeleteTheElementAtAnyPosition {

	public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         System.out.println("enter the size of the array");
         int size=sc.nextInt();
         System.out.println("the size of the array is " + size);
         System.out.println("Enter the elements into the array.");
         int[] array= new int[size];
        for(int i=0;i<size;i++) {
        	System.out.println("enter the element at the index" + i+ ":");
        	array[i]=sc.nextInt();
        }
        System.out.println("the array is " + Arrays.toString(array));
        System.out.println("enter the position to delete the element");
        int position = sc.nextInt();
        if(position<1 || position>size) {
        	System.out.println("out of bound");
        }
       int deletedElement=array[position-1];
        int[] updatedArray= new int[size-1];
        
        System.out.println("the deleted element is " + deletedElement);
        for(int i=0;i<position-1;i++) {
        	updatedArray[i]=array[i];
        }
        for(int i=position;i<size;i++) {
        	updatedArray[i-1]=array[i];
        }
        System.out.println("The updated array is " + Arrays.toString(updatedArray));
        sc.close();
	}

}
