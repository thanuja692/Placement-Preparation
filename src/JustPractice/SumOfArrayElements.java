package JustPractice;
import java.util.Scanner;
import java.util.Arrays;
public class SumOfArrayElements {

	public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size=sc.nextInt();
        System.out.println("the size of the array is " + size);
        int[] array=new int[size];
        System.out.println("enter the elements into te array");
        for(int i=0;i<size;i++) {
        	System.out.println("enter the element at the index " + i + " is : ");
        array[i]=sc.nextInt();
        }
        System.out.println("the array with elements is " + Arrays.toString(array));
        if(size==0) {
        	System.out.println("the array is empty");
        	sc.close();
        	return;
        }
        int sum=0;
        for(int j=0;j<size;j++) {
        	sum=sum+array[j];
        }
        System.out.println("the sum of the array " + sum);
        	}

}
