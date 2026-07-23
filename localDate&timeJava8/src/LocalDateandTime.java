import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateandTime {
	public static void main(String[] args)

	{
		DateTimeFormatter onlydatepattern = DateTimeFormatter.ofPattern("dd-mm-yy");

		String onlydate = LocalDateTime.now().format(onlydatepattern);
		System.out.println(onlydate);
	}
}