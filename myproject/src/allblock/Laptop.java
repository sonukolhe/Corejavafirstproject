package allblock;




public class Laptop {
int x=10;	

static {
	
	System.out.println("static block");
}
static {
	String  name="lenovo";
	System.out.println("2nd static block");
}
	Laptop (){
		
		
	System.out.println("single parameter constructor");
	
//nonstatic block	
	}
	{
	System.out.println("nonstatic block");
	x=100;
	System.out.println(x);
	}
	public void m1(int i  ) {
		
		System.out.println(i);
		System.out.println("method");
	}
	public static void main(String[] args) {
	Laptop l=new Laptop();
			
			
			

	
	}

}
	

