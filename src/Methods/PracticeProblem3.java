package Methods;

public class PracticeProblem3 {
  public static int findMax(int a,int b) {
	  if(a>b){
		  return a;
	  }
	  else {
		  return b;
	  }
  }
	public static void main(String[] args) {
          int result=findMax(12,20);
          System.out.println(result);
	}

}
