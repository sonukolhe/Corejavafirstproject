
public class Test implements DefaultandStatic {

	@Override
	public void m2() {
		System.out.println("test m2 method");
		
	}
	public static void main(String[] args) {
		DefaultandStatic ds=new Test();
		ds.m2();
	}

}
