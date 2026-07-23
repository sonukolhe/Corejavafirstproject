package Method;




public class Demo {

	public Demo() {
		System.out.println("|default constructor");
			
		}
	Demo(int i){
	System.out.println("single parameter constructor");
	System.out.println(i);
			
		}
	
	Demo(String s, float f)	{
		System.out.println("two parameter constructor");
		System.out.println(s +""+f);
	
	}
		
	
	Demo(double d, int i, String s){
		System.out.println("three parametarized construcor");
		System.out.println(d+ ""+i+""+s);
	}
	Demo(long l){
		
	}
	Demo(boolean b,char c,String e, int i){
		System.out.println("four parametarized constructor");
		
		System.out.println(b+""+c+""+e+""+i);
		
		
	}
	
	Demo(Product p){
		
		System.out.println(p.productid);
		System.out.println(p.productname);
		System.out.println(p.productprice);
		
		
			}
		
		
		
			
		
	
			
			
		
		
			
		
	
		public static void main(String[] args) {
			System.out.println("main method");
			Demo demo = new Demo();
			Demo demo2= new Demo(10);
			Demo demo3=new Demo("abc",10.123f);
		 	Demo demo4 = new Demo(10.10,20,"xyz");
			Demo demo5= new Demo(true,'A',"ABC",20);
			Demo demo6=new Demo(9309738092l);
			Product product=new Product();
		product.productid=24;
		product.productname="mobile";
		product.productprice=25000.00f;
		}
}