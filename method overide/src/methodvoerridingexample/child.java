package methodvoerridingexample;

public class child  extends parent{
	@Override
	public void m1() {
		System.out.println("overrided method");
		
	}
	@Override
	public void m2(int i) {
	System.out.println("20");
	}
	@Override
	public double m3() {
		return 20.1213;
	}
	@Override
	public parent m4() {
		child c=new child();
		return c;
	}
	@Override
	protected void m5() {
	System.out.println("child overroded method");
	}
	private void m6() {
		System.out.println("child m6 overuded method");
	}
	public static void m7() {
		System.out.println("child static");
	}
	public static void main(String[] args) {
		
		parent p=new child();//mix object
	//	p.m7();
		child .m7();
		parent.m7();
	}
		
		














	}
	
