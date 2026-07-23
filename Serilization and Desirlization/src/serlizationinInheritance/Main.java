package serlizationinInheritance;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Main {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Child cd = new Child();
		cd.setCname("ram");
		cd.setCid(1);

//	   	FileOutputStream fs=new FileOutputStream("abc.txt");
//	ObjectOutputStream obj=new ObjectOutputStream(fs);
//	obj.writeObject(cd);
//	System.out.println("done");
//	}

		// for deserilization
		FileInputStream f = new FileInputStream("abc.txt");
	ObjectInputStream obj = new ObjectInputStream(f);
		Child chid = (Child) obj.readObject();
		System.out.println(chid);
	}

}
