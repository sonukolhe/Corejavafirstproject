package Mapinterface;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import javax.print.attribute.HashAttributeSet;

public class MapDemo {

	public static void main(String[] args) {
		Map<Integer, String> map = new HashMap<Integer, String>();
		map.put(10, "java");
		map.put(20, "cpp");
		map.put(15, "python");
		map.put(null, "html");
		map.put(null, "css");// html ko override to css
		map.put(10, "angular");// overided java to angular
		System.out.println(map);

		Set<Integer> key = map.keySet();
		Iterator<Integer> keyint = key.iterator();
		while (keyint.hasNext())
			;
		Integer eachvalues = keyint.next();

		System.out.println(eachvalues + "" + map.get(eachvalues));

	}

}
