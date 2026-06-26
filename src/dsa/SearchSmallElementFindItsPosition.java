
//6. Search Minimum Element

//Find the smallest element in the array and print its position.

package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class SearchSmallElementFindItsPosition {

	public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         System.out.println("enter the size of the array");
         int size= sc.nextInt();
         System.out.println("the size of the array is " + size);
         int[] array=new int[size];
         System.out.println("Enter the elements into the array");
         for(int i=0;i<size;i++) {
        	 System.out.println("enter the element at the index " + i + " is : ");
        	 array[i]=sc.nextInt();
         }
         System.out.println("the elements in the array is " + Arrays.toString(array));
         int min =array[0];
         int position=0;
         for(int j=1;j<size;j++) {
        	 if(array[j]<min) {
        		 min=array[j];
        		 position=j;
        	 }
         }
         System.out.println("the smallest element in the array is " + min);
         System.out.println("the smallest eleemnt at the position is " + (position+1));
         sc.close();
	}

}
