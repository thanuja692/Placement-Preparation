package dsa;
import java.util.Arrays;
import java.util.Scanner;

public class DeleteTheElementAtFirstPosition {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the size of the Array");
		int size=sc.nextInt();
		System.out.println("The size of the Array is " + size);
		int[] array=new int[size];
		System.out.println("Enter the elements into the array");
		for(int i=0;i<size;i++) {
			System.out.println("Enter the element at the index " +i+ ":");
			array[i]=sc.nextInt();
		}
		System.out.println("the elements in the array is " + Arrays.toString(array));
		System.out.println("delete the element at the first position is");
		int delete=array[0];
		System.out.println("The deleted element is " + delete);
		int[] updateArray=new int[size-1];
		for(int i=1;i<size;i++) {
			updateArray[i-1]=array[i];
		}
		System.out.println("The updated array is " + Arrays.toString(updateArray));
		
		sc.close();
	}

}
