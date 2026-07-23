package multiplecatchblockownpractice;

public class multiplecatchblock1 {
	public static void main(String[] args) {
		try {
			String s=null;
			System.out.println(s.length());
			
			
			
			
		}catch (ArithmeticException e) {
			System.out.println("Arithmetic exception ");
			
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Arrayindexoutofbondexception occur");
		}
		catch (Exception e) {
	//		System.out.println("parent exception occurs");
		}
		System.out.println("exit from method");

	}
}
