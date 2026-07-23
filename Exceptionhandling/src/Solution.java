
public class Solution {
	
	public static void main(String[] args) {
		System.out.println("this statement will be executed ");
		try {
			
			Integer i=new Integer("abc");
			System.out.println("value of i is "+ i);
			
		} catch (Exception e) {
			e.printStackTrace();// it print exception on console
		}
	}

}
