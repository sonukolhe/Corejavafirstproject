package stringexample;

public class B {
	public static void main(String[] args) {
		
	
	String s="pune";
	String s1="Pune";
	String s2="jalna";
	String s3=new String("jalna");
	String s4=new String().intern();
	System.out.println(s==s4);
	System.out.println(s==s1);
	
	

}
}