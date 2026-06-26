package dsa;

import java.util.Arrays;

public class ArrayTraversal {

	public static void main(String[] args) {
             int[ ] marks= {10,20,30,40,50};
             //System.out.println("The value at the index zero " + marks[1]);
             //forward traversal
//             for(int i=0;i<marks.length;i++) {
//            	 System.out.println("Print all elements " + marks[i]);
//             }
             //Reverse Traversal
//             for(int i=marks.length-1;i>=0;i--) {
//            	 System.out.println("Reverse Array Elements is " + marks[i]);
//             }
             
             //for each loop 
             for(int students :marks) {
            	 System.out.println("The Loop " + students);
             }
	}

}
