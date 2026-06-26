package Patterns;
import java.util.Scanner;
public class SolidSquare {

	public static void main(String[] args) {
Scanner sc= new Scanner(System.in);

System.out.println("enter the size of the pattern");
int size=sc.nextInt();
System.out.println("the size of the square is " + size);
for(int i=0;i<size;i++) {
	for(int j=0;j<size;j++) {
		System.out.print("* ");
	}
	System.out.println();
}
sc.close();
	}

}
