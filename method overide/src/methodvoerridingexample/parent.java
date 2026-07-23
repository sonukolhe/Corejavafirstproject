package methodvoerridingexample;

public class parent {
	public void m1() {
		System.out.println("pareent m1 method");
	}
	public void m2(int i) {
		System.out.println("parent m2 memthod");
	}
	public double m3() {
	System.out.println("parent m3 method");
	return 10.123;
	}
	public parent m4() {
		System.out.println("parent m4 method");
		parent p=new parent ();
		return p;
	}
	protected void m5 () {
		System.out.println("parent m5 memthod");
	}
	private void m6() {//within class scope
		System.out.println("private method");
	}
	public static void m7() {//cant override but it can be same access
		System.out.println("parent static method");
	
	
}
	

}
