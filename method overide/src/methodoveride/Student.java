package methodoveride;

public class Student {
private int studentid;
private String studentname;
private long studentcontact;
private boolean ispassed;
private char studentdivison;
private  int studentpanno;
@Override
public String toString() {
	return "Student [studentid=" + studentid + ", studentname=" + studentname + ", studentcontact=" + studentcontact
			+ ", ispassed=" + ispassed + ", studentdivison=" + studentdivison + ", studentpanno=" + studentpanno + "]";
}


}
