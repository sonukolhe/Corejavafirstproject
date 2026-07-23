package com.expectionhandlingexample;

public class solution {
	public static void main(String[] args) {
		System.out.println("this statement will be executed");
		//try catch block
		try {
			System.out.println("----try block-----");
			Integer i= new Integer ("abc");
			System.out.println("value of i:"+i);
			System.out.println("try block end");
		} catch (Exception e) {
			System.out.println("----catch block---");
			e.printStackTrace();
			
		}
		System.out.println("now this statement will also be excuted");
		
		
	}

}
