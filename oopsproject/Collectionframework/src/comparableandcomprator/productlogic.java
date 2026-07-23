package comparableandcomprator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class productlogic {
	public static void main(String[] args) {
		Product p=new Product(20,"mobile",5000);
		Product p1=new Product(15,"Laptop",7000);
		Product p2=new Product(11,"TV",10000);
		Product p3=new Product(56,"charger",5500);
		Product p4=new Product(77,"bag",30000);
		List<Product> listofproduct=new ArrayList<Product>();
		Collections.addAll(listofproduct,p,p1,p2,p3,p4);
		
		System.out.println("----before sorting-----");
		for(Product product:listofproduct) {
			
			System.out.println(product);
		}
		Collections.sort(listofproduct);
		System.out.println("---After sorting----");
		for(Product product:listofproduct) {
			System.out.println(product);
		}
		
	}

}
