package com.exception;

public class Trypipeoperatorexample {
	public static void main(String[] args) {
		try {
		
			System.out.println("try block");
			String s=args[0];
			//Exception ...>>200child
			System.out.println("value of s is"+s);
			int i=Integer.parseInt(s);
			System.out.println("value of s is"+s);
			int j=10/i;
			System.out.println("value of j is"+j);
			String s1=null;
			System.out.println(s1.length());
		
			
			
					
			
		
			
			
			
			
		}catch ( ArrayIndexOutOfBoundsException | ArithmeticException|NullPointerException e  ){

			e.printStackTrace();
	
		}
System.out.println("exit from main method");


}
	
	}		