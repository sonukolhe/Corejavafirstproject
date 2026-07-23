package modifiersexample2;

import modifiersexample.protectedtest;

public class Demo  extends protectedtest {
	@Override
	protected String m1() {
		return "pune";
	}

	public static void main(String[] args) {
		Demo d = new Demo();
		System.out.println(d.pid);
		System.out.println(d.m1());
		d.m1();
		
		
		
		
}
}