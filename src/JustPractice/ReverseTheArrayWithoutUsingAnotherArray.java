//Reverse an array in-place(without new array)



package JustPractice;
import java.util.Scanner;
import java.util.Arrays;
public class ReverseTheArrayWithoutUsingAnotherArray {

public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
            System.out.println("enter the size of the array");
            int size=sc.nextInt();
            int[] array=new int[size];
            System.out.println("enter the elements into the array");
            for(int i=0;i<size;i++) {
            	System.out.println("enter the element at the index " + i + " is : ");
            	array[i]=sc.nextInt();
            	
            }
            System.out.println("the array with elements is " + Arrays.toString(array));
            for(int i=0;i<size/2;i++) {
            	
            		int temp=array[i];
            		array[i]=array[size-1-i];
            		array[size-1-i]=temp;
            	
            }
            System.out.println("the result array is " + Arrays.toString(array));
        	sc.close();

	}

}
