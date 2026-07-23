package finalkeyword;

public  class employee {
	int empid=10;
	final String empname="ram";
	String empaddres="sambhajinagr";
	float empsalary=25000.00f;
	short  empworkigday=30;
	boolean itismanager=true;
	char empdepartment='A';
	
	public void m1() {
		System.out.println("m1 method");
	}
	public static void main(String[] args) {
		
	final	employee e=new employee();
		
		
		System.out.println(e.empid+e.empname+ e.empsalary+e.empworkigday);
	System.out.println(e.empdepartment);
	
	}
	

}
