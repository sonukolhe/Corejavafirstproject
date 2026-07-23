
public class Demo {
	int id;
	String name;

	public Demo(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

// custom contain based checking
	@Override
	public boolean equals(Object obj) {
		try {

			int id1 = this.id;
			String name1 = this.name;

			Demo demo = (Demo) obj;
			int id2 = demo.id;

			String nam2 = demo.name;
			if (id1 == id2 && name1.equals(nam2)) {
				return true;
			} else {
				return false;
			}

		} catch (Exception e) {
			return false;
		}
	}

	public static void main(String[] args) {
		Demo d1 = new Demo(10, "ram");
		Demo d2 = new Demo(11, "sham");
		Demo d3 = new Demo(10, "ram");
		System.out.println(d1.equals(d2));
		System.out.println(d1.equals(d3));
		System.out.println(d1.equals(null));
		System.out.println(d1.equals("ram"));
	}

}
