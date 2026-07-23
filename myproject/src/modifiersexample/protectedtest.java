package modifiersexample;

public class protectedtest extends Student {
	
	@Override
	public void m1() {
		System.out.println("hello");
	}
	
	protected int pid = 1000;

	protected protectedtest() {
	}


	

	public static void main(String[] args) {
	Student s=new Student();
	
		
}
}