package JustPractice;
import java.util.Scanner;
import java.util.Arrays;
public class MoveZerosAtTheEnd {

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
      System.out.println("the array with the elements is " + Arrays.toString(array));
      if(size==0) {
    	  System.out.println("array is empty");
    	  sc.close();
    	  return;
      }
      int index=0;
      for(int j=0;j<size;j++) {
    	     	  if(array[j]!=0) {
    	     		  array[index]=array[j];
    		  index++;
    	  }
      }
      while(index<size) {
    	  array[index]=0;
    	  index++;
      }
      System.out.println("the array is " + Arrays.toString(array));
	}

}
