package singleAyyars;
import java.util.Scanner;
public class maxElement {
public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    System.out.println("enter the size of array");
    int n=sc.nextInt();
    int[] arr = new int[n];
    int i;
    System.out.println("enter the values into the array");
    for(i=0;i<n;i++) {
    	System.out.println("Enter the value of index"+i+":");
    	arr[i]=sc.nextInt();
    	
    }
    //System.out.println(arr[i]);
    int max =arr[0];
    for(i=1;i<n;i++) {
    	if(arr[i]>max) {
    		max=arr[i];
    	}
    }
    System.out.println("the max element int he array is"+max);
    sc.close();
	}

}
