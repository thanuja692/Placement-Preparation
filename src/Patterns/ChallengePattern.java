package Patterns;
import java.util.Scanner;
public class ChallengePattern {

	public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter the size of the triange");
       int size=sc.nextInt();
       System.out.println("the size of the triangle is " + size);
       for(int i=1;i<=size;i++) {
    	   for(int j=1;j<=size-i;j++) {
    		   System.out.print("  ");
    	   }
    		   for(int k=1;k<=i;k++) {
    			   System.out.print("* " );
    		   }
    	   
    	   System.out.println();
       }
       sc.close();
	}

}
