package parametarizedconstructor;

public class Demo {
	public Demo() {
	}
	
	public Demo(int i) {
		System.out.println("single parametr constructor");
		System.out.println(i);
	}
	Demo(String s, float f){
		System.out.println(s+""+f);
	}
Demo(double d,int i,String s){
	System.out.println(d+""+i+""+s);
}
Demo (boolean b,char c){
	System.out.println(b+""+c);
}
Demo  (Product p){
	
}
public static void main(String[] args) {
	System.out.println("main method");
Demo demo=new Demo();
	
}
}

