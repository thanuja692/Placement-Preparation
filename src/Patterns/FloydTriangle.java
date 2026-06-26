package Patterns;

import java.util.Scanner;
public class FloydTriangle {

	public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number of rows");
        int rows=sc.nextInt();
        System.out.println("the rows is " + rows);
        int num=1;
        for(int i=1;i<=rows;i++) {
        	for(int j=1;j<=i;j++) {
        		System.out.print(num + " ");
        		num++;
        	}
        	System.out.println();
        }
        sc.close();
	}

}
