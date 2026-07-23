package logicalexample;

public class Returntypeexample {
	int x=10;//global variable
	public int m2() {
		int x=200;
		System.out.println(x);//
	Returntypeexample	 r=new Returntypeexample();
	r.x=20;
		System.out.println(x);//
		r.x=x;
		System.out.println(r.x);
		new Returntypeexample().x=500; 
		return m3();
	}
	public int m3() {
		return new Returntypeexample().x=700;
	}
	public static void main(String[] args) {
		Returntypeexample t=new Returntypeexample();
		System.out.println(t.x);//
		int i=t.m2();//
		System.out.println(i);//
	}

	}

	


