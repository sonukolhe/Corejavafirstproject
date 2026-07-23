package map;

import java.util.HashMap;
import java.util.Map;
public class Mapexample {
	public static void main(String[] args) {
		//map 
		//hashmap
		Map<Integer, String> map =new HashMap<Integer,String>();
		//K-V pair
		map.put(101, "akshay");
		map.put(102, "ram");
		map.put(null, "sham");
		map.put(null,"abc" );
		map.put(null, null);
		System.out.println(map);
		System.out.println(map.size());
		System.out.println(map.containsKey(102));
		System.out.println(map.containsValue("ram"));
		// key ----->> values
		String s=map.get(101);
		System.out.println(s);
		String value =map.get(null);
		System.out.println(value);
		map.remove(null);//key object
		System.out.println(map);
		
		
		
	}

}
