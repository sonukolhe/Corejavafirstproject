package list;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;


public class productlistexample {
	public static void main(String[] args) {
		product p=new product( 20 ,"mobile ",20.000);
		product p1=new product(30,"laptop",50.000);
		product p2 =new product(40,"car",100.000);
		//collection 
		List<product>productList=new ArrayList<product>();
		productList.add(p);
		productList.add(p1);
		productList.add(p2);
		System.out.println(productList);
		System.out.println("using interface");//one by one index 
		Iterator<product> itr=productList.iterator();
		while (itr.hasNext()) {
			product pr=itr.next();//object
			System.out.println(pr);
			System.out.println("----using for each loop-----");
			for(product prt:productList) {
			System.out.println(prt);
		}
		
	}
	}

}
