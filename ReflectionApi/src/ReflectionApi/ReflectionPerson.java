package ReflectionApi;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReflectionPerson {
	public static void main(String[] args) {
		try {
			Class personmetadata = Class.forName("ReflectionApi.Person");

			Constructor consofperson = personmetadata.getDeclaredConstructor();
			consofperson.setAccessible(true);
			Object personobj = consofperson.newInstance();
		System.out.println("----for field-----");
		
	Field[] declarefield =personmetadata.getDeclaredFields();
	for( Field field:declarefield) {
		field.setAccessible(true);
		System.out.println(field.get(personobj));
		System.out.println("for method");
	Method declaremethod =	personmetadata.getDeclaredMethod("m1");
	declaremethod.setAccessible(true);
	declaremethod.invoke(personobj);
	}
		} catch (Exception e) {
		}
	}

}
