package Clone;

public class Main {

	public static void main(String[] args) throws CloneNotSupportedException {

		Location l = new Location(1);

		Car c = new Car(102, l);
		// print orignal car details

		System.out.println("---before clone---");

		System.out.println(c.cid + "---" + c.location.lid);
// crate a colned car object (deep clone)
		// modify the location lid of the cloned car object

		Car carcopy = (Car) c.clone();

		carcopy.location.lid = 2000;

		System.out.println("After clone---");

		System.out.println("origanal car:-" + c.cid + "----" + c.location.lid);

		System.out.println("copy car:-" + carcopy.cid + "-----" + carcopy.location.lid);
	}

}
