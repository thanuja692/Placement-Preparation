//1. Linear Search
//Search an element in an array and print its position.


package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class SearchingElement1 {

public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
          System.out.println("enter the size of the array");
          int size=sc.nextInt();
          System.out.println("the size of the array is " + size);
          int[] array=new int[size];
          System.out.println("enter the elements into the array");
          for(int i=0;i<size;i++) {
        	  System.out.println("The element at the index " + i + ":");
        	  array[i]=sc.nextInt();
          }
          System.out.println("The elements in the array is " + Arrays.toString(array));
          System.out.println("enter the element to search");
          int element = sc.nextInt();
          System.out.println("the searching element is " + element);
          boolean found=false;
          for(int j=0;j<size;j++) {
        	  if(array[j]==element) {
        		  System.out.println("the searching element is found");
        		  System.out.println("the element found at " + (j+1));
        		  found=true;
        		  break;
        	  }
          }
          if(found==false) {
        	  System.out.println("the searching element is not found");
          }
          
          
sc.close();
	}

}
