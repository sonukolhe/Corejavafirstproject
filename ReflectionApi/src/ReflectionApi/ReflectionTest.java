
package ReflectionApi;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
// private thing use outside class by using reflection api

public class ReflectionTest {

	public static void main(String[] args) {
		try {

			Class studentmetadata = Class.forName("ReflectionApi.Student");
			Constructor stucons = studentmetadata.getDeclaredConstructor();
			stucons.setAccessible(true);
			Object stuobj = stucons.newInstance();

			System.out.println("----for field-----");
			Field[] declarefield = studentmetadata.getDeclaredFields();

			for (Field field : declarefield) {
				field.setAccessible(true);
				System.out.println(field.get(stuobj));
			}
			System.out.println("---for method---");
			Method declaremethod = studentmetadata.getDeclaredMethod("m1");
			declaremethod.setAccessible(true);
			declaremethod.invoke(stuobj);//method call 
		} catch (Exception e) {
		}
	}

}
