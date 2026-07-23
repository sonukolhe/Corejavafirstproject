package superthiskeyword;

public class child {
int i=100;
int j=20;
public void m1() {

}
public void m2() {
	System.out.println("m2 method");
	System.out.println(this .i);
	System.out.println(this.j);
	System.out.println(super.i)
	
}
public void m3() {
	

}
public static void main(String[] args) {
	child c =new child();
	c.m1();
	c.m2();
	c.m3();
}


}

