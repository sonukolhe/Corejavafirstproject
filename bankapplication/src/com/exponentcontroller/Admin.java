package com.exponentcontroller;
import java.util.Scanner;
import com.exponentserviceimple.kotak;
import com.exponentservice.Rbi;
public class Admin {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		Rbi r=new kotak();

		
		
		
		boolean flag=true;
		while (flag) {
			System.out.println("_________________________________");
		System.out.println("   |   welcome to kotak bank        |");
		System.out.println("1:-|    register account            |");
		System.out.println("2: |   show account details         |");
		System.out.println("3: | showaccountbalance             | ");
		System.out.println("4: |       withdrawmoney            |  ");
		System.out.println("5: |     depositmoney               | ");    
		System.out.println("6: |     updateaccountdetails       | " );
		System.out.println("7: | !!!!exit!!!!!                  |  " );
		System.out.println("   |________________________________| " );
	
		System.out.println("*****enter the choice********");
	
		int ch =s.nextInt();
		switch(ch) {
		case 1:
			r.registeraccountdetails();
			 break;
		case 2:
			r.showaccountdetails();
			break;
		case 3:
			r.showaccountbalance();
			break;
		case 4:
			r.showaccountbalance();
			break;
		case 5:
			r.depositmoney();
			break;
		case 6:
			r.updateacountdetails();
			break;
		case 7:
			flag=false;
			break;
			default:
				System.out.println("wrong choice");
			
			
		}
	} 
		s.close();
		System.out.println("-------------thanks for creating Acoount visit  again---------");
	
	}
		
	}


