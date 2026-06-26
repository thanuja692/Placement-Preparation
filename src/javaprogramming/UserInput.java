package javaprogramming;

import java.util.Scanner;

public class UserInput {

	public static void main(String[] args) {
		int age;
		String name;
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the age");
		  age =  sc.nextInt();
		  sc.nextLine(); 
		System.out.println("enter the name");
		  name = sc.nextLine();
		  System.out.println("age is:"+age);
		  System.out.println("name is:"+name);
		System.out.println("type of the age:"+((Object)age).getClass().getSimpleName());
		System.out.println("type of the name:"+name.getClass().getSimpleName());
		sc.close();
		

	}

}
