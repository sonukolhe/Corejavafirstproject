package arrayselfpractice;

public class Copyingarray {
	public static void main(String[] args) {
		//declaring source array
	char[] copyfrom={'s','o','n','u',};	
	//declaring destination array
	char[]copyTo=new char[3];
	//copying array using system.arraycopy()method
	System.arraycopy(copyfrom,1,copyTo,3,2);
	//printing the destination array
	System.out.println(String.copyValueOf(copyTo));
	
	}

}
