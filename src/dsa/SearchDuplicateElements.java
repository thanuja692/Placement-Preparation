//9. Search Duplicate Elements
//
//Find all duplicate elements in the array.
//
//Example:
//
//Array: 10 20 30 20 40 10
//
//Output:
//Duplicate elements are:
//10
//20


package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class SearchDuplicateElements {

	public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter the size of the array");
       int size=sc.nextInt();
       System.out.println("the size of the array is " + size);
       int[] array=new int[size];
       System.out.println("enter the elements into the array");
       for(int i=0;i<size;i++) {
    	   System.out.println("enter the element at the index " + i + " is : ");
    	   array[i]=sc.nextInt();
       }
       System.out.println("the array with the eleemnts is " + Arrays.toString(array));
       System.out.println("the duplicate elements are:");
       for(int j=0;j<size;j++) {
    	   for(int k=j+1;k<size;k++) {
    		  if(array[j]==array[k]) {
    			  System.out.println(array[j]);
    		  break;
    		  }
    	   }
    	   
       }
       sc.close();
	}

}
