
public class Main {
	Main() {
		System.out.println("default constructor");
	}

	// By default compile will keep super()calling statement here
	Main(int i) {
		this();
		System.out.println("first constructor");
	}
	Main(int i, int j) {
		this();
		System.out.println("second constructor");
	}
	Main(double d, String s) {
		super();
		System.out.println("third constructor");
	}

	Main(boolean b) {
		this();
		System.out.println("fourth constructor");

	}

	public static void main(String[] args) {
		System.out.println("main method");
		Main m = new Main();
		Main m1 = new Main(10);
		Main m2 = new Main(11, 12);
		Main m3 = new Main(1000, "name");
		Main m4 = new Main(true);

	}

}
