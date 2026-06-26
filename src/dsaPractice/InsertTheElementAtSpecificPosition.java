package dsaPractice;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Scanner;

public class InsertTheElementAtSpecificPosition {

	public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the Size of the Array");
        int Size=sc.nextInt();
        System.out.println("The size of the Array is " + Size);
        int[] Array=new int[Size];
  for(int i=0;i<Size;i++) {
	  System.out.println("Enter the Elements in the Array at index " + i + ":");

	  Array[i]=sc.nextInt();
  }
 System.out.println("The elements in the arrays is " +Arrays.toString(Array));
  int[] updateArray = new int[Size+1];
  System.out.println("The size of the updated array is " +updateArray.length);
  System.out.println("The updated Array is " + Arrays.toString(updateArray));
  
  System.out.println("Enter the position where you want enter the element");
  int position = sc.nextInt();
  System.out.println("enter the element want to insert at that"+position+":");
  int element=sc.nextInt();
  for(int i=0;i<position;i++) {
	  updateArray[i]=Array[i];
  }
  updateArray[position-1]=element;
  for(int i=position;i<updateArray.length;i++) {
	  updateArray[i]=Array[i-1];
  }
		  System.out.println("The array is"+Arrays.toString(updateArray));
  
	}

}
