// Write a Java program with a method:
//
// public static String checkStudent(int marks, boolean hasId)
//
// Conditions:
// 1. If marks are greater than or equal to 35
//    - If hasId is true  return "Allowed for exam"
//    - Otherwise  return "ID card required"
// 2. Otherwise  return "Failed in internal"
//
// In main():
// - Call the method with: checkStudent(40, true);
// - Store the returned value in a String variable
// - Print the result
//
// Expected Output:
// Allowed for exam
package Methods;

public class NestedConditionif2 {
      public static String checkStudent(int marks,boolean hasId ) {
    	  if(marks>=35) {
    		  if(hasId) {
    			  return "Allowed for Exam";
    		  }
    		  else {
    			  return "Id Required";
    		  }
    	  }
    	  else {
    		 return  "Failed in Internal";
    	  }
      }
	public static void main(String[] args) {
         String result = checkStudent(35,true);
         System.out.println(result);
	}

}
