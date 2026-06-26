//2. Count Occurrences
//
//Search an element and count how many times it appears in the array.
//
//Example:
//
//Array: 10 20 10 30 10
//Search: 10

//Output:
//10 is present 3 times


package dsa;
import java.util.Scanner;
import java.util.Arrays;
public class CountOccurances {

	public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter the size of the array");
       int size=sc.nextInt();
       System.out.println("the size of the array is " + size);
       int[] array=new int[size];
       System.out.println("enter the elements into the array");
       for(int i=0;i<size;i++) {
    	   System.out.println("the element at the index " + i + ":");
    	   array[i]=sc.nextInt();
    	   
       }
       System.out.println("the elements in the array is " + Arrays.toString(array));
       System.out.println("enter the element to search");
       int element = sc.nextInt();
       System.out.println("the search element is " + element);
       
      int count=0;
      for(int j=0;j<size;j++) {
    	  if(array[j]==element) {
    		  count++;
    		  
    	  }
      }
      if(count>0) {
    	  System.out.println("the element found " + count + " times");
      }
      else {
    	  System.out.println("the element is found in this array");
      }
      sc.close();
	}

}
