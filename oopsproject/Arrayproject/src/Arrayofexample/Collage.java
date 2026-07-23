package Arrayofexample;

public class Collage {
	public Student[] addstudentdetails() {
		Student s=new Student();
		s.id=10;
		s.name="ram";
		s.address="pune";
		Student s2=new Student();
		s2.id=11;
		s2.name="sham";
		s2.address="jalna";
		Student s3=new Student();
		s3.id=15;
		s3.name="abc";
		s3.address="pcmc";
		Student [] arrayofstudent= {s,s2,s3};
		return arrayofstudent;

		
		
	}
	

}
