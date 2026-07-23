package list;

import java.util.ArrayList;
import java.util.List;

public class world {
	
		
	

	public List< List<List<String>>> addCountry() {
	

		List<String> maharashtra = new ArrayList<String>();
		maharashtra.add("Pune");
		maharashtra.add("Mumbai");
		maharashtra.add("Nagpur");

		List<String> gujarat = new ArrayList<String>();
		gujarat.add("SUrat");
		gujarat.add("Vapi");
		gujarat.add("Gandhinagar");

		List<List<String>> india = new ArrayList<List<String>>();
		india.add(maharashtra);
		india.add(gujarat);



		 
		        List<String> usAArizona = new ArrayList<>();

		        usAArizona.add("Phoenix");
		        usAArizona.add("Tucson");
		        usAArizona.add("Flagstaff");


		        List<String> usACalifornia = new ArrayList<>();
		        usACalifornia.add("Los Angeles");
		        usACalifornia.add("San Francisco");
		        usACalifornia.add("San Diego");
		       

		        List<String> usANewYork = new ArrayList<>();
		        usANewYork.add("New York City");
		        usANewYork.add("Buffalo");
		        usANewYork.add("Albany");

				List<List<String>> USA = new ArrayList<List<String>>();
				USA.add(usAArizona);
				USA.add(usACalifornia);
				USA.add(usANewYork);
				
		        
		      List< List<List<String>>> world =new ArrayList <List<List<String>>>();
		        world.add(india);
		        world.add(USA);
		        return world;
	}
	public static void main(String[] args) {
		
	
	
		      world w=new world() ;
		      List<List< List<String>>>india =w.addCountry();
		      List<List< List<String>>> USA =w.addCountry();
		      System.out.println(india);
		      System.out.println(USA);
		    
		
		 
}

}