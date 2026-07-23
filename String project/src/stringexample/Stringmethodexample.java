package stringexample;

public class Stringmethodexample {
	public static void main(String[] args) {
		String s=" iam a girl";
		System.out.println(s);
		s=s.trim();
		System.out.println(s);
		s=s.toUpperCase();
		System.out.println(s);
		s=s.toLowerCase();
		System.out.println(s);
		char[]chararray=s.toCharArray();
		for(char c:chararray) {
			System.out.println(c);
			String[]strarray=s.split("");
		for(String s1:strarray) {
				System.out.println(s1);
				int i=s.indexOf(c);
			System.out.println(i);
				
			}
		}
		
	}

}
