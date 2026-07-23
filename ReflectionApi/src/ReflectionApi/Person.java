package ReflectionApi;

public class Person {
	private int pid=20;
	private String pname="ram"
;
	private Person () {
		System.out.println("private constructor");
	}
	private void m1() {
		System.out.println("private method of person class");
	}
}
