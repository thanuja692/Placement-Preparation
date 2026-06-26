//Insert an element in the middle of an array


package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class InsertElementAtTheMiddleOfTheArray {

	public static void main(String[] args) {
           Scanner sc= new Scanner(System.in);
           System.out.println("enter the size of the array");
           int size = sc.nextInt();
           System.out.println("the size of the array is " + size);
           int[] array = new int[size];
           System.out.println("Enter the elements into the array");
           for(int i=0;i<size;i++) {
        	   System.out.println("enter the element at the index " + i + ":");
        	   array[i]=sc.nextInt();
           }
           int[] updateArray=new int[size+1];
           int position=size/2;
           System.out.println("enter the element to insert");
           int element = sc.nextInt();
           
           
          
        	   for(int j=0;j<position;j++) {
        		   updateArray[j]=array[j];
        	   }
               updateArray[position]=element;

        	   for(int k=position+1;k<updateArray.length;k++) {
        		   updateArray[k]=array[k-1];
        	   
           }
           
           
           System.out.println("the array is " +Arrays.toString(updateArray));
           
        	   
           
           sc.close();
	}

}
