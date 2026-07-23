
public class SearchElementinArray {
	public static void main(String[] args) {
		
		int a []= {5,2,6,10};
		int value=32;
		boolean flag=true;
		for(int i=0;i<a.length; i++) {
			
		
			if(a[i]==value) {
				flag=false;
			}
			
		}
		
		if(flag) {
			System.out.println("not contain");
			
		}else {
			System.out.println("contain");
		}
	}

}
