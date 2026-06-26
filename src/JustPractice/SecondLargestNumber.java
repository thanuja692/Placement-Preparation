//Find second largest element



package JustPractice;
import java.util.Arrays;
import java.util.Scanner;
public class SecondLargestNumber {

	public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter the size of the array");
       int size=sc.nextInt();
       int[] array=new int[size];
       System.out.println("enter the elements into the array");
       for(int i=0;i<size;i++) {
    	   System.out.println("enter the element at the index " + i + " is :");
    	   array[i]=sc.nextInt();
    	   
       }
       Arrays.sort(array);
       System.out.println("the array is " + Arrays.toString(array));
       int largest=array[size-1];
       boolean found=false;
       for(int j=size-2;j>=0;j--) {
       if(array[j]!=largest) {
    	   System.out.println("the second largest element is " + array[j]);
    	   found=true;
    	   break;
       }
       
       
       
       }
       if(!found) {
    	   System.out.println("no largest eleemnt is not found");
       }
       sc.close();
	}

}
