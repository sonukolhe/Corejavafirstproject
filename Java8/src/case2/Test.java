package case2;

public class Test implements A, B {

	@Override
	public void m1() {
		// TODO Auto-generated method stub
		A.super.m1();
	}

	public static void main(String[] args) {
		A a = new Test();
		a.m1();
	}

}
