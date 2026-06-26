//3. Find Maximum and Minimum Element
//Input array
//Find:
//Largest element
//Smallest element


package dsaPractice;
import java.util.Arrays;
import java.util.Scanner;
public class MaximumAndMinimum {

	public static void main(String[] args) {
          Scanner sc= new Scanner(System.in);
          System.out.println("Enter the size of the Array");
          int size=sc.nextInt();
          int[] array=new int[size];
          System.out.println("enter the elements to the Array");
          for(int i=0;i<array.length;i++) {
        	  System.out.println("The Element at the index " + i + " :");
        	   array[i]=sc.nextInt();
       
          }
          System.out.println("The Array is " + Arrays.toString(array));
          
          //Maximum Element of an Array
          int max=array[0];
          int min=array[0];
          for(int i=0;i<array.length;i++) {
        	  if(array[i]>max) {
        		  max=array[i];
        	  }
        	  if(array[i]<min) {
        		  min=array[i];
        	  }
        	 
          }
          System.out.println("The maximum element of an array is : " + max);
    	  System.out.println("The minimum element of an array is : " + min);
    	  sc.close();
	}

}
