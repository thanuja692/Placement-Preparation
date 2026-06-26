//Insert an element into a sorted array while maintaining sorted order



package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class InsertAnElementsInTheOrder {

	public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         System.out.println("enter the size of the array");
         int size=sc.nextInt();
         System.out.println("the size of the array is " + size);
        int[] array=new int[size];
        //sorting order logic
        for(int i=0;i<size;i++) {
        	for(int j=1;j<i;j++) {
        		int temp=array[i];
        		array[i]=array[j];
        		array[j]=temp;
        	}
        }
        System.out.println("enter the elements into the array");
        for(int k=0;k<size;k++) {
        	System.out.println("enter the element at the index " +k+ ":");
        	array[k]=sc.nextInt();
        }
      //sorting order logic
        for(int i=0;i<size;i++) {
        	for(int j=i+1;j<size;j++) {
        		if(array[i]>array[j]) {
        		int temp=array[i];
        		array[i]=array[j];
        		array[j]=temp;
        	}
        }
        }
  
        System.out.println("the sorted array is " +Arrays.toString(array));
         sc.close();
	}

}
