package stringexample;

public class A {
	public static void main(String[] args) {
		
	
	String s="vijay";
	String s1="vijay";
	String s2="vijay";
	String s3="Vijaykumar";
	String s4= new String("vijay");
	String s5=new String ("vijay").intern();
	System.out.println(s == s5);//true
	System.out.println(s==s3);//false
	System.out.println(s==s4);
	//equals method //content
	System.out.println(s.equals(s));
	System.out.println(s.equals(s1));
	//==operator refrences or address 
	System.out.println(s==s1);//true
	System.out.println(s==s4);
	System.out.println(s==s2);//true
	System.out.println(s==s5);
	System.out.println(s2==s3);//because case not same
	System.out.println(s2==s4);//
	System.out.println("conctent check only");
	System.out.println(s.equalsIgnoreCase(s2));
	

}

	


		 

	}
	
	


