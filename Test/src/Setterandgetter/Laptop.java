package Setterandgetter;

public class Laptop {

	private String name;
	private int warranty;
	private String color;
	private int features;
	private float price;
	private char lapmodel;

public void setname(String lapname) {
name =lapname;
}
public String getname() {
	return name;
}
public void setwarranty (int lapwarranty) {
	warranty=lapwarranty;
}
public int getwarranty() {
	return warranty;
}
public void setfeauture(int lapfeauture) {
 features=lapfeauture;
}
public int getfeauture() {
	return features;
	
}
public void setprice (float lapprice) {
	price=lapprice;
}
public float getprice() {
	return price;
}
public void setcolor (String lapcolor) {
	color=lapcolor;
}
public String getcolor() {
	return color;
	
}
public static void main(String[] args) {
	Laptop l=new Laptop();
	l.setname("lenovo");
	l.setwarranty(2);
	l.setcolor("grey");
	l.setprice(25000.00f);
System.out.println(l.getname()+""+l.getwarranty()+""+l.getcolor()+""+l.getprice());
	Employee employee=new Employee();
	employee.setname("sonu");
	employee.setid(86);
	employee.setsalary(55000.00f);
	System.out.println(employee.getname()+""+employee.getsalary()+""+employee.getid());
	Laptop laptop2=new Laptop();
	laptop2.setname("apple");
	laptop2.setcolor("pink");
	laptop2.setprice(20000.00f);
	laptop2.setwarranty(1);
	System.out.println(laptop2.getname()+""+laptop2.getcolor()+""+laptop2.getprice()+""+laptop2.getwarranty());
}
}


