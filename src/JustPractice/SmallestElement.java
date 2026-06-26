package JustPractice;
import java.util.Scanner;
import java.util.Arrays;
public class SmallestElement {

	public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     System.out.println("enter the size of the array");
     int size=sc.nextInt();
     System.out.println("the size of the array " + size);
     int[] array= new int[size];
     System.out.println("enter the elements into the array");
     for(int i=0;i<size;i++) {
    	 System.out.println("enter the element at the index " + i +  " is : ");
    	 array[i]=sc.nextInt();
    	 
     }
     System.out.println("the elements in the array is " + Arrays.toString(array));
     if(size==0) {
     	System.out.println("the size of the array is null");
     	sc.close();
     	return;
     }
    int min=array[0];
    for(int j=1;j<size;j++) {
    	if(array[j]<min) {
    		min=array[j];
    	}
    }
    System.out.println("the smallest element in the array is " + min);
    
     sc.close();
	}

}
