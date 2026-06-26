package javaprogramming;
import java.util.Scanner;

public class TypeOftheInput {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the input");
		if(sc.hasNextInt()) {
			int i = sc.nextInt();
			System.out.println("you given the input is int"+i);
		}
		else if(sc.hasNextFloat()){
			float f=sc.nextFloat();
			System.out.println("you give the input is float"+f);
		}
		else {
			String s= sc.nextLine();
			System.out.println("you enter the input is non-numerical input"+s);
		}
		sc.close();
	}

}
