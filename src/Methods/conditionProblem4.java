package Methods;

public class conditionProblem4 {
     public static String checkDay(int day) {
    	 if(day==1) {
    		 return "MONDAY";
    	 }
    	 else if(day==2) {
    		 return "TUESDAY";
    	 }
    	 else if(day==3) {
    		 return "WEDNESDAY";
    	 }
    	 else {
    		 return "INVALID DAY";
    	 }
     }
	public static void main(String[] args) {
         String result=checkDay(2);
         System.out.println(result);
	}

}
