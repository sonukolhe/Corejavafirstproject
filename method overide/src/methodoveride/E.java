package methodoveride;

public class E extends D {
@Override
public void m1() {
	System.out.println("m1 override method");
}
public static void main(String[] args) {
	E e=new E();
	e.m1();
}
	
}

