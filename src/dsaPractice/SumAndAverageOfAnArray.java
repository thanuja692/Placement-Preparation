//2. Find Sum and Average of Array
//Take user input
//Calculate:
//Sum
//Average


package dsaPractice;
import java.util.Arrays;
import java.util.Scanner;

public class SumAndAverageOfAnArray {

	public static void main(String[] args) {
           Scanner sc= new Scanner(System.in);
           System.out.println("enter the size of the array:");
           int size=sc.nextInt();
           System.out.println("the size of the array is " + size);
           int[] array=new int[size];
           System.out.println("enter the elements into the array");
           for(int i=0;i<array.length;i++) {
        	   System.out.println("The elemets at the index " + i + ":");
        	   array[i]=sc.nextInt();
           }
           System.out.println("The Array is " + Arrays.toString(array));
           //sum of the Array
           
           int sum=0;
           for(int j=0;j<array.length;j++) {
        	   sum+=array[j];
           }
           System.out.println("The sum of an Array is " + sum);
                      //Average of an Array
           System.out.println("The Average of an Array is " + (double)sum/size);
           
         sc.close();  
	}

}
