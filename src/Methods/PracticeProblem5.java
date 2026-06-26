package Methods;

public class PracticeProblem5 {
   public static String getGrade(int marks) {
	   if(marks>90) {
		   return "A";
	   }
	   else {
		   return "B";
	   }
   }
	public static void main(String[] args) {
             String result=getGrade(98);
             System.out.println(result);
	}

}
