package mocktestscenario;

public class Test {
	void Test() {
		System.out.println("aaa");
	}
	void m1() {
		System.out.println("london");

	}

	Test() {
		System.out.println("Americ");
	}

	public static void main(String[] args) {
		System.out.println("main method");
		Test t = new Test();
		t.m1();
		t.Test();
		
		
	}
}
// output : America
// because we didnt call method

