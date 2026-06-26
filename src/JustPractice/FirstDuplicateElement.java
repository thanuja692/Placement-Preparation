package JustPractice;
import java.util.Scanner;
import java.util.Arrays;
public class FirstDuplicateElement {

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
        System.out.println("the elements in the array is " + Arrays.toString(array));
        int duplicate=0;
        boolean found=false;
        for(int j=0;j<size;j++) {
        	for(int k=j+1;k<size;k++) {
        		if(array[j]==array[k]) {
        			duplicate=array[j];
        			found=true;
        			break;
        		}
        		}
        	if(found) {

            	break;
            }
    	
        }
        
        if(found) {
        	System.out.println("the first duplicate element is " + duplicate);
        	
        }
        else {
        	System.out.println("the first duplicate element is not found");
        }
        sc.close();
	}

}
