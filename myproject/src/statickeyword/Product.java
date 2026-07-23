package statickeyword;

public class Product {
	int id;//nonstatic variable;
	String pname;//non static variabl;
static	String  ptype="mobile";//staticvariable;

public static void m1() {
	System.out.println("static method");
	System.out.println(ptype);
	Product p=new Product();
	System.out.println(p.id);
	System.out.println(p.pname);
}
public void m2() {
	System.out.println("non static method");
	System.out.println(id);
	System.out.println(pname);
	System.out.println(ptype);
}
public static void main(String[] args) {
	Product p =new Product();
	p.m2();
	m1();
}
	
	
}


	


