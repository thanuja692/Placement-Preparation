package Methods;

public class ConditionProgram3 {
  public static String getGrade(int marks) {
	  if(marks>=90) {
		  return "A";
		  
	  }
	  else if(marks>=70) {
		  return "B";
	  }
	  else if (marks>=50) {
		  return "C";
	  }
	  else {
		  return "Fail";
	  }
  }
	public static void main(String[] args) {
         String result=getGrade(76);
         System.out.println(result);
	}

}
