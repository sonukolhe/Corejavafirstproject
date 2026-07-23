package Setterandgetter;

public class Chear {

private String name;
private String quality;
private int quantaty;
private String color;
private int leg;
private float price;
private short garranty;

public void setname(String chearownname) {
	name=chearownname;
	}
public String getname() {
	return name;
}
public void setquality(String chearquality) {
	quality=chearquality;
}
public String getquality() {
	return quality;
}
public void setquanaty(int chearquantaty) {
	quantaty=chearquantaty;
}
public int getquantaty() {
	return quantaty;
}
public void setcolor(String chearcolor) {
	color=chearcolor;
}
public String getcolor() {
	return color;
}
public void setleg (int chearleg) {
	leg=chearleg;
}
public int getleg() {
	return leg;
}
	public static void main(String[] args) {
		Chear c =new Chear();
		c.setname("restchear");
		c.setquality("good");
		
		c.setcolor("white");
		c.setleg(4);
		System.out.println(c.getname()+""+c.getquality()+""+c.getcolor()+""+c.getleg());
		
		
	}
	
	
	
	
	
}

