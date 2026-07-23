package methodoveride;

public class Employee extends Student {
int employeeid;
float employeesalary;

public void m1() {
	
}
public static void main(String[] args) {
Employee e=new Employee();
System.out.println(e);
}
}