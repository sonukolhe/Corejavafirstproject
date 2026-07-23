package toStrinng;

public class Car {

	int carno;
	String carname;
	boolean isitelectronic;
	float carprice;
	String carcolor;
	short carwarranty;

	@Override
	public String toString() {           
	return "Car [carno=" + carno + ", carname=" + carname + ", isitelectronic=" + isitelectronic + ", carprice="
				+ carprice + ", carcolor=" + carcolor + ", carwarranty=" + carwarranty + "]";
	}

	public static void main(String[] args) {
		Car c = new Car();
		c.carno = 1245;
		c.carname = "bmw";
		c.isitelectronic = true;
		c.carprice = 45000.0f;
		c.carcolor = "black";
		System.out.println(c);
	}

}
