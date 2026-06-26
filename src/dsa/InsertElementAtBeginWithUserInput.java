package dsa;
import java.util.Arrays;

import java.util.Scanner;


public class InsertElementAtBeginWithUserInput {

	public static void main(String[] args) {
		
		
		Scanner sc= new Scanner(System.in);
		       System.out.println("Enter the size of the Array");
		       int size=sc.nextInt();
		       System.out.println("The Size of the Array is " + size);
		       int[] numbers=new int[size];
		       System.out.println("Enter the elements in the Array");
		       for(int i=0;i<size;i++) {
		    	   numbers[i]=sc.nextInt();
		       }
		       
		       System.out.println("give me one value to insert at zero position");
		       int newNumber=sc.nextInt();
		       int[] updateArraySize=new int[numbers.length+1];
		       updateArraySize[0]=newNumber;
		       for(int i=0;i<numbers.length;i++) {
		    	   updateArraySize[i+1]=numbers[i];
		       }
		       
		       System.out.println("The values in the Array is " + Arrays.toString(numbers));
		       System.out.println("the new array size is " +updateArraySize.length);
		       System.out.println("The values in the new array is  " +Arrays.toString(updateArraySize));
		       
			sc.close(); 

		

	}

}
