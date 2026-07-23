package abstraction;

public class mysqldatabase implements mydatabase {

	@Override
	public void commit() {
	System.out.println("mysqldatabase commit method"); 
	
		
	}

	@Override
	public void rollback() {
		System.out.println("mysql rollback memthod");
	
		
	}
	public void m1() {
		System.out.println("class mysqldatabse own memthod");
	}
	public static void main(String[] args) {
		
	}

}
