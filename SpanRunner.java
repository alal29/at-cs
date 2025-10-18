import java.util.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import static java.lang.System.*;

public class SpanRunner {
	public static void main(String args[]) throws IOException {

		Scanner file = new Scanner(new File("spantoeng.dat"));
		SpanishToEnglish one = new SpanishToEnglish();

		int count = file.nextInt();

		for (int i = 0; i < count; i++) {
				String sent = file.nextLine();
				one.putEntry(sent);
			}
		
		
		while (file.hasNextLine()) {
			String sent = file.nextLine();
			System.out.println(one.translate(sent));
		}
		
		System.out.println(one);
		
	
		

	}
}