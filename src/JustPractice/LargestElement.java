package JustPractice;
import java.util.Scanner;
import java.util.Arrays;
public class LargestElement {

	public static void main(String[] args) {
   Scanner sc= new Scanner(System.in);
   System.out.println("enter the size of the array");
   int size=sc.nextInt();
   System.out.println("the size of the array is " + size);
  int[] array=new int[size];
  System.out.println("enter the elements into the array");
  for(int i=0;i<size;i++) {
	  System.out.println("enter the element at the index " + i + " is : ");
	  array[i]=sc.nextInt();
  }
  System.out.println("the array with elements is " + Arrays.toString(array));
  int max=array[0];
  for(int j=1;j<size;j++) {
	  if(array[j]>max) {
		  max=array[j];
	  }
  }
  System.out.println("the largest element in the array is " + max);
   sc.close();
	}

}
