import java.lang.reflect.Method;

public class Exponent {
	public static void main(String[] args) {
		String s=new String();
	Class class1=	s.getClass();
	 Method[] declaredmethod=class1.getDeclaredMethods();
	 for( Method methodname:declaredmethod) {
		 System.out.println(methodname.getName());
		 
	 }

	}
	
 
	}
	


