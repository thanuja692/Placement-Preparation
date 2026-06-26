
// Write a Java program with a method:
//
// public static String checkOrder(double amount, boolean isMember)
//
// Conditions:
// 1. If amount is greater than or equal to 1000
//    - If isMember is true  return "Discount applied"
//    - Otherwise return "No member discount"
// 2. Otherwise  return "Minimum amount not reached"
//
// In main():
// - Call the method with: checkOrder(1500, true);
// - Store the returned value in a String variable
// - Print the result
//
// Expected Output:
// Discount applied
package Methods;

public class NestedConditonProgram3 {
        public static String checkOrder(double amount, boolean isMember) {
        	if(amount>=1000) {
        		if(isMember) {
        			return "Discount Applied"; 
        		}
        		else {
        			return "No Member discount";
        		}
        	}
        	else {
        		return "Minimum amount not reached";
        	}
        }
	public static void main(String[] args) {
          String result = checkOrder(1000,true);
          System.out.println(result);
	}

}
