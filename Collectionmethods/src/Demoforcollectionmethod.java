import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Demoforcollectionmethod {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		Collections.addAll(list, 50, 20, 52, 56, 85, 90);
		System.out.println(list);

		Collections.sort(list);
		System.out.println(Collections.max(list));
		System.out.println(Collections.min(list));
	}

}
