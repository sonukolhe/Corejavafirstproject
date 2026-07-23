package classmanagementsysstem;

public class Addstudentdetails {
	
	
	public static void main(String[] args) {
		Course c=new Course();
		c.setCid(20);
		c.setCname("java");
		
		Faculty f=new Faculty();
		f.setFid(20);
		f.setFname("pune");
		f.setCourse(c);
		
		Batch b=new Batch();
		b.setBid(20);
		b.setBname("fullstack java");
		b.setFaculty(f);
		
		Student s=new Student();
		s.setSid(10);
		s.setSname("sonu");
		s.setBatch(b);
	
	
		System.out.println(s);
		System.out.println(b);
		System.out.println(f);
		System.out.println(c);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
