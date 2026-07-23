package OptionalClassEx;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OptionalClassEx {
	public static void main(String[] args) {
		
		Student s=new Student(12,"raju","null");
		List<Student>stulist=new ArrayList<Student>();
		
		stulist.add(new Student(10,"rahul","pune"));
		stulist.add( new Student(2,"pooja", "jalna"));
		stulist.add( new Student(3,"ram","pcmc"));
		stulist.add( new Student(5,"sonu",null));
		
//	Optional<String> offnullable=	Optional.ofNullable(s.getSaddress());
//	//if (offnullable.isPresent()) {
//	System.out.println(offnullable.orElse("value is null here"));
		
		for ( Student stu :stulist) {
			Optional<String> offnullable = Optional.ofNullable(stu.getSaddress());
		//	System.out.println(offnullable.orElse("value is not present:-"+ stu.getSid()));
			System.out.println(offnullable.orElseThrow(() -> new NullPointerException("value is null")));

	}
	}}
