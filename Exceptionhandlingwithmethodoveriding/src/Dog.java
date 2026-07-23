import java.io.IOException;

public class Dog extends Animal {

	@Override
	public void soundmaker() throws IOException {
		System.out.println("method of child class");
}
	public static void main(String[] args) throws IOException {
		Animal a=new Dog();
		a.soundmaker();
	}
}