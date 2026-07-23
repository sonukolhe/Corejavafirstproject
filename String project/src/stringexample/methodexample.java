package stringexample;

public class methodexample {
	//valueof method example
	public static void main(String[] args) {
		//convertprimitiv datatypes 
	int i=20;
		double d=1.20;
		boolean b=true;
		String intString=String.valueOf(i);
		String doubleString=String.valueOf(d);
		String booleanstring=String.valueOf(b);
		System.out.println(i);
		System.out.println(b);
		System.out.println(d);
		//convert object to string
		String s=new String();
		String sString=String.valueOf(s);
	System.out.println(s);
	//convertarray tostring
	char[]chararray= {'a','b','c'};
	for (char c:chararray) {
		System.out.println(c);
	}
		
	}

}
