package com.exception;

public class Trywithmultiplecatchblock {
	public static void main(String[] args) {
		System.out.println("main method");
		try {
			System.out.println("try block");
		String s=	args[0];//array indexoutofbondexception
		//arryis  empty so thatswhy it will give this exceptio
		System.out.println("value of s is"+s);
		//0....::string .....>>integer
		int i=Integer.parseInt(s);
		System.out.println("value of s is"+s);
		int j=10;//i arithmaticexception
		System.out.println("value of j is "+j);
		// sub class---->>same level class,parent class
		String str=null;
		}catch (ArrayIndexOutOfBoundsException e) {
			System.out.print("Arrayoutofbondexception handle");
			e.printStackTrace();
		}catch(ArithmeticException e) {
			System.out.println("arithmatic exception handle");
			e.printStackTrace();
		}catch (NullPointerException e) {
			System.out.println(".....nullpoineter exception handle");
			e.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();
			
		}
		System.out.println("exit from main method ");
	}

}
