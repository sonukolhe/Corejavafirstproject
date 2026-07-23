
public class totalcharinString {
	
	public static void main(String[] args) {
		String str="iam sonu and i leraning java ";
		int count=0;
		// loop through each char in the string 
		for (int i=0;i<str.length();i++) {
			char c=str.charAt(i);// get the char at index 
			if(c!=' ') {//ignore spaces
				count ++;
			}
			
		}
		System.out.println("Total char excluding spaces:"+count);
	}

}
