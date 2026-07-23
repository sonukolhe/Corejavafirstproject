
public class Demo {
	
	public void m1() {
		System.out.println(" wothout parametr method");
	}
	
	public void m2(int i) {
		System.out.println("single parametr maethod");
		System.out.println(i);// 10 will be print
	}
	
	public void m3(String s,double d) {
		System.out.println("double parametarized method");
		System.out.println(s+""+d);
	}
	public void m4(int i,int i1,int i2) {
		System.out.println("threee parametr method");
		System.out.println(i+"" +i1+""+i2);
		
	}
	public void m5(char c, float f, int i ,String s) {

}
	public void displaydata(Student s) {
		
		
	}
	public static void main(String[] args) {
		Demo d=new Demo();
		d.m1();
		d.m2(10);
		d.m3("sonu", 10000);
		d.m4(10, 11, 12);
	}
}