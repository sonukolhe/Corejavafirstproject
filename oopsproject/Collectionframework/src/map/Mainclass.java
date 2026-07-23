package map;

import java.util.HashMap;
import java.util.Map;

public class Mainclass {
	public static void main(String[] args) {
		Product p1 = new Product(10, "abc", 10000);
		Product p2 = new Product(11, "ram", 5000);
		Product p3 = new Product(12, "akshay", 500000);
		Map<String, Product> map = new HashMap<String, Product>();
		map.put("bike", p1);
		map.put("mobile", p2);
		map.put("laptop", p3);
		System.out.println(map.size());
		Product p = map.get("abc");
		System.out.println(p.pid + "" + p.pname + "" + p.pprice);
	}
}
