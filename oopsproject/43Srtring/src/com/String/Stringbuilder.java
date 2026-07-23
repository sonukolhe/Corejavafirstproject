package com.String;

public class Stringbuilder {
	public static void main(String[] args) {
		
	
	StringBuilder sb=new StringBuilder("hi");
	sb.append("welcome");
	System.out.println(sb);
	String s=new String("hello");//heapmemory
	s.concat("welcome");
	System.out.println(s);
	String s1=new String("hello");
	System.out.println(s1);
	System.out.println(s==s1);
	String s2="hii";//string constant pool
	char[]arrays2=s2.toCharArray();
	StringBuilder sb1=new StringBuilder();
	
	
	


}
}