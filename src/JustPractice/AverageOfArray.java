package JustPractice;
import java.util.Scanner;
import java.util.Arrays;
public class AverageOfArray {

	public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter the size of the array");
       int size=sc.nextInt();
       System.out.println("the size of the array is " + size);
       int[] array=new int[size];
       System.out.println("enter the elements into the array");
       
       for(int i=0;i<size;i++) {
    	   System.out.println("enter the element at the index " + i + " is :  " );
    	   array[i]=sc.nextInt();
       }
       System.out.println("the elements in the array is " + Arrays.toString(array));
       if(size==0) {
    	   System.out.println("array is empty");
    	   sc.close();
    	   return;
       }
       int sum=0;
      
       for(int j=0;j<size;j++) {
    	   sum=sum+array[j];
       }
       double average= (double)sum/size;
       System.out.println("the average of the array is " + average);
       
	}
}
