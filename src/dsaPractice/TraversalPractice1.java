//1. Read and Print Array Elements
//Take array size from user
//Input elements
//Print all elements using:
//Normal for loop
//Reverse loop
//For-each loop


package dsaPractice;
import java.util.Scanner;
//import java.util.Arrays;

public class TraversalPractice1 {

	public static void main(String[] args) {
          Scanner sc= new Scanner(System.in);
          System.out.println("enter the size of the array");
          int size=sc.nextInt();
          System.out.println("The size of the array is " + size);
          int[] Array=new int[size];
          for(int i=0;i<Array.length;i++) {
          System.out.println("enter the element at the index " + i +":");
          Array[i]=sc.nextInt();
          }
//          System.out.println("The elements in the array is " + Arrays.toString(Array));
          //forward Traversal
          for(int j=0;j<Array.length;j++) {
        	  System.out.println("The Arrays Elements Using forward traversal is: " +Array[j]);
          }
          //Reverse Traversal
          for(int k=Array.length-1;k>=0;k--) {
        	  System.out.println("The Reverse Array Elemensts is " + Array[k]);
          }
          //for each loop
          for(int hello:Array) {
        	  System.out.println("The Array traversal using for-each loop is " + hello);
        	  
          }
          sc.close();
          
	}

}
