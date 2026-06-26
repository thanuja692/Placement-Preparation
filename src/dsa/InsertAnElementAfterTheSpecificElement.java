package dsa;

import java.util.Arrays;
import java.util.Scanner;

public class InsertAnElementAfterTheSpecificElement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array size
        System.out.println("Enter the size of the array");
        int size = sc.nextInt();

        int[] array = new int[size];

        // Input elements
        System.out.println("Enter the elements into the array");

        for (int i = 0; i < size; i++) {
            System.out.println("Enter the element at index " + i);
            array[i] = sc.nextInt();
        }

        System.out.println("The array is " + Arrays.toString(array));

        // Specific element
        System.out.println("Enter the specific element");
        int specificElement = sc.nextInt();

        // Search element
        int index = -1;

        for (int i = 0; i < size; i++) {

            if (array[i] == specificElement) {
                index = i;
                break;
            }
        }

        // Element not found
        if (index == -1) {
            System.out.println("Element not found");
            return;
        }

        // New element
        System.out.println("Enter the new element");
        int newElement = sc.nextInt();

        // New array
        int[] updateArray = new int[size + 1];

        // Copy elements till specific element
        for (int i = 0; i <= index; i++) {
            updateArray[i] = array[i];
        }

        // Insert after specific element
        updateArray[index + 1] = newElement;

        // Copy remaining elements
        for (int i = index + 2; i < updateArray.length; i++) {
            updateArray[i] = array[i - 1];
        }

        System.out.println("Updated array is " + Arrays.toString(updateArray));

        sc.close();
    }
}