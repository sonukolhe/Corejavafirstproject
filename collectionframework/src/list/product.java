package list;

public class product {
	int pid;
	String pname;
	double price;
	public product(int pid, String pname, double price) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.price = price;
	}
	@Override
	public String toString() {
		return "product [pid=" + pid + ", pname=" + pname + ", price=" + price + "]";
	}
	
//data get set
}
