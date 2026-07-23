
public interface DefaultandStatic {

	default void m1() {
		System.out.println("default method");
	}
	
	public abstract void m2();
	

	public static void  m3() {
		System.out.println("static method");
		
	}
}
