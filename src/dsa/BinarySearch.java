//7. Binary Search
//
//Search an element using Binary Search in a sorted array.



package dsa;
import java.util.Arrays;
import java.util.Scanner;
public class BinarySearch {

	public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
System.out.println("enter the size of the array");
int size= sc.nextInt();
System.out.println("the size of the array is " + size);
int[] array=new int[size];
System.out.println("enter the elements into the array ");
for(int i=0;i<size;i++) {
	System.out.println("enter the element at the index " + i + " is : ");
	array[i]=sc.nextInt();
}
Arrays.sort(array);
System.out.println("the array with the elements is  " + Arrays.toString(array));
System.out.println("Enter the element you want to search in the array");
int element = sc.nextInt();
System.out.println("the searching elemnt is " + element);
boolean found=false;
int low=0;
int high=size-1;
while(low<=high) {
	int mid=(low+high)/2;
	if(array[mid]==element) {
		System.out.println("the element is found at the index" + mid);
		found=true;
		break;
		
	}
	else if(element>array[mid]) {
		low=mid+1;
	}
	else {
		high=mid-1;
	}
	
}
if(!found) {
	System.out.println("the elemnt is not found in this array ");
}

	}
}
