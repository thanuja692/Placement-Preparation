package dsaPractice;

import java.util.Arrays;

public class InsertElement99AtZeroPosition {

	public static void main(String[] args) {
            int[] numbers= {5,10,15,20};
            int newNumber=99;
            int[] updateArray=new int[numbers.length+1];
            updateArray[0]=newNumber;
            for(int i=0;i<numbers.length;i++) {
            	updateArray[i+1]=numbers[i];
            }
            System.out.println("Updated Array Length ="+ updateArray.length);
            System.out.println(Arrays.toString(numbers));
            System.out.println("After Insert the element 99 in the updated array is"+Arrays.toString(updateArray));
	}

}
