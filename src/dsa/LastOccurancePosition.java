//4. Find Last Occurrence
//
//Find the last occurrence position of an element in the array.

package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class LastOccurancePosition {

	public static void main(String[] args) {
          Scanner sc= new Scanner(System.in);
          System.out.println("Enter the sie of the array");
          int size=sc.nextInt();
          System.out.println("the size of the array is " + size);
          int[] array=new int[size];
          System.out.println("enter the elements into the array");
          for(int i=0;i<size;i++) {
        	  System.out.println("enter the element at the index " + i + " is : ");
        	  array[i]=sc.nextInt();
        	  
          }
          System.out.println("The elements in the array is " + Arrays.toString(array));
          System.out.println("enter the element to search ");
          int element =sc.nextInt();
          boolean found=false;
          for(int j=size-1;j>=0;j--) {
        	  if(array[j]==element) {
        		  System.out.println("the element is found at " + (j+1));
        		  found=true;
        		  break;
        		  
        	  }
          }
          if(!found) {
        	  System.out.println("the element is found in this array");
        	  
          }
          sc.close();
	}

}
