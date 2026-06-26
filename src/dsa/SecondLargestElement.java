//8. Search Second Largest Element
//
//Find the second largest element in the array.



package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class SecondLargestElement {

	public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     System.out.println("enter the size of the array");
     int size=sc.nextInt();
     System.out.println("the size of the array is " + size);
     int[] array=new int[size];
     System.out.println("Enter the elements into the array.");
     for(int i=0;i<size;i++) {
    	 System.out.println("enter the element at the index " + i + " is : ");
    	 array[i]=sc.nextInt();
     }
 //Arrays.sort(array);
     System.out.println("the elements in the array is " + Arrays.toString(array));
     //this logic works only when array is sorted
//     int secondLargest=array[size-2];

     
     //now i will do this with unsorted array
     int largest=Integer.MIN_VALUE;
     int secondLargest=Integer.MIN_VALUE;
     for(int j=0;j<size;j++) {
    	 if(array[j]>largest) {
    		 secondLargest=largest;
    		 largest=array[j];
    	 }
    	 else if(array[j]>secondLargest && array[j]!=largest) {
    		 secondLargest=array[j];
    	 }
     }
     //System.out.println("The second largest element is " + secondLargest);
     if(secondLargest == Integer.MIN_VALUE) {
    	    System.out.println("Second largest element does not exist");
    	}
    	else {
    	    System.out.println("The second largest element is " + secondLargest);
    	}
     sc.close();
	}

}
