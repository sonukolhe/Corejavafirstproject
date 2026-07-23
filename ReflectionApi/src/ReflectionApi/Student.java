package ReflectionApi;

public class Student {
	private int id = 10;
	private String name = "sonu";
	private String address = "jalna";

	private Student() {
		System.out.println("private Constructor");
		
	}
	private void m1() {
		System.out.println("private method");
	}

}
