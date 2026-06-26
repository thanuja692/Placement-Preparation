package Patterns;
import java.util.Scanner;
public class RightTriangle {

	public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter the size of the triangle");
       int size=sc.nextInt();
       System.out.println("the size of the triangle is " + size);
       for(int i=1;i<=size;i++) {
    	   for(int j=1;j<=i;j++) {
    		   System.out.print("* ");
    	   }
    	   System.out.println( );
       }
       sc.close();
	}

}
