package modifiersexample;

public class Student {
	private int sid=63;
	private String sname="archu";
	private String Saddress="pune";
	private boolean isipassed=true;
	private char sdivision='A';
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getSaddress() {
		return Saddress;
	}
	public void setSaddress(String Saddress) {
		this.Saddress = Saddress;
	}
	public boolean isIspassed() {
		return isipassed;
	}
	public void setIspassed(boolean isipassed) {
		this.isipassed = isipassed;
	}
	public char getSdivision() {
		return sdivision;
	}
	public void setSdivision(char sdivision) {
		this.sdivision = sdivision;
	}
	public void m1() {
		System.out.println("student m1 memthod");
	}
		public static void main(String[] args) {
		Student    s= new Student();
		s.setSid(23);
		s.setSname("archu");
		s.setIspassed(true);
		s.setSaddress("jalna");
		s.setSdivision('A');
System.out.println(s.getSname());
		System.out.println(s.getSid());
		System.out.println(s.getSdivision());
		System.out.println(s.getSaddress());
		System.out.println(s.getSdivision());
		}
}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
	


