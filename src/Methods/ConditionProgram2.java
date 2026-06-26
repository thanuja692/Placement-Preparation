package Methods;

public class ConditionProgram2 {
 public static String CheckPositiveOrNegative(int num) {
	 if(num>0) {
		 return "Positive";
	 }
	 else {
		 return "Negative";
	 }
 }
	public static void main(String[] args) {
         String result = CheckPositiveOrNegative(-5);
         System.out.println(result);
	}

}
