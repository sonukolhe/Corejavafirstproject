package Anonymus;

import java.security.DomainCombiner;

public class Test {
	public void m1() {
		System.out.println("m1 method test");
	
	}
	public static void main(String[] args) {
		Test t=new Test() {
			public void m1() {
				System.out.println("m1 method anonymous class");
			}
		};
			t.m1();
			
		
	
	
}
}