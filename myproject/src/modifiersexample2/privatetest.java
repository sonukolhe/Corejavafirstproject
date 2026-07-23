package modifiersexample2;

public class privatetest extends protectedtest {
	private int id=10;
	private privatetest() {
	}
	private int m1() {
		return 100;
	
	}
	public void m2() {
		m1();
	}
	public static void main(String[] args) {
		privatetest t=new privatetest();
		System.out.println(t.id);
		t.m1();
	}
}
