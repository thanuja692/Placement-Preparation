package dsa;
import java.util.Arrays;
public class InsertingElementAtZeroPosition {

	public static void main(String[] args) {
           int[] numbers= {10,20,30,40,50};
           int newNumber=70;
           int[] updateArray =new int[numbers.length+1];
//           System.out.println(Arrays.toString(updateArray));
           updateArray[0]=newNumber;
           int i;
           for(i=0;i<numbers.length;i++) {
       	 
        	   updateArray[i+1]=numbers[i];
        	   
           }
           System.out.println(Arrays.toString(updateArray));
           System.out.println(Arrays.toString(numbers));
	}

}
