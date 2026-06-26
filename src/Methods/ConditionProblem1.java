package Methods;

public class ConditionProblem1 {
     public static String isEven(int num) {
    	 if(num%2==0) {
    		 return "Even Number";
    	 }
    	 else {
    		 return "Odd Number";
    				 }
     }
	public static void main(String[] args) {
           String result=isEven(8);
           System.out.println(result);
	}

}
