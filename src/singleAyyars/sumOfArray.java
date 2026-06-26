package singleAyyars;
import java.util.Scanner;
public class sumOfArray {
public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("enter the no.of values into an array");
      int size= sc.nextInt();
      int[] n= new int[size];
      int sum=0; 
      for(int i=0;i<n.length;i++) {
    	  System.out.println("Enter the value for add");
    	  n[i]=sc.nextInt();
    	sum+=n[i];
      }
      System.out.println(sum);
      //average of array elements
      System.out.println(sum/size);
      sc.close();
      
	}

}
