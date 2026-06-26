package JustPractice;
import java.util.Scanner;
import java.util.Arrays;
public class CountFrequencyOfElement {

	public static void main(String[] args) {
Scanner sc= new Scanner(System.in);
System.out.println("enter the size of the array");
int size=sc.nextInt();
System.out.println("The size of the array is " + size);
int[] array=new int[size];
System.out.println("enter the elements into the array");
for(int i=0;i<size;i++) {
	System.out.println("enter the element at the index " + i + " is : ");
	array[i]=sc.nextInt();
}
System.out.println("the elements in the array is " + Arrays.toString(array));


for(int j=0;j<size;j++) {
	boolean alreadyCount=false;
	for(int l=0;l<j;l++) {
		if(array[j]==array[l]) {
			alreadyCount=true;
			break;
		}
	}
	if(alreadyCount) {
		continue;
	}
	int count=0;
	for(int k=0;k<size;k++) {
		if(array[j]==array[k]) {
			
			count++;
			
		}
	}
	
	System.out.println(array[j]+ "->" + count);

	
}
sc.close();
		}

}
