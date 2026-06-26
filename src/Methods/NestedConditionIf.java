//Write a Java program with a method:
//
//public static String checkLogin(String username, String password)
//
//Conditions:
//1. If username is "admin"
//   - If password is "1234"  return "Login successful"
//   - Otherwise  return "Wrong password"
//2. Otherwise  return "Invalid username"
//
//In main():
//- Call the method with: checkLogin("admin", "1234");
//- Store the returned value in a String variable
//- Print the result
//
//Expected Output:
//Login successful




package Methods;

public class NestedConditionIf {
     public static String checkLogin(String username,String password) {
    	 if(username.equals("admin") ){
    		 if(password.equals("1234")) {
    			 return "Login Successfull";
    		 }
    		 else {
    			 return "Wrong Password";
    		 }
    	 }
    		 else {
    			 return "Login Failed";
    		 }
    	 }
     
	public static void main(String[] args) {
        String result =checkLogin("admin","1234");
        System.out.println(result);
	}

}
