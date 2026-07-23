package Clone;

public class Car implements Cloneable {
	 int cid;

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public Location getLocation() {
		return location;
	}

	public void setLocation(Location location) {
		this.location = location;
	}

	Location location;

	public Car(int cid, Location location) {
		super();
		this.cid = cid;
		this.location = location;

	}

	@Override
	public String toString() {
		return "Car [cid=" + cid + ", location=" + location + "]";
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		
		//return super.clone();
		// for create new object deepcopy
		Location l=new Location(location.lid);
		Car c=new Car(cid,l);
		return c;
	}

}
