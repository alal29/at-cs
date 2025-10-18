
import java.util.Map;
import java.util.TreeMap;
import java.util.Scanner;
import static java.lang.System.*;

public class SpanishToEnglish
{
	private Map<String,String> pairs;

	public SpanishToEnglish()
	{
		pairs = new TreeMap<String,String>();

	}

	public void putEntry(String entry)
	{
		String[] list = entry.split(" ");
		String key = "";
		String value = "";
		for(int i = 0; i<list.length; i++) {
			if(i%2==0) {
				key = list[i];
			}
			else {
				value = list[i];
			}
			pairs.put(key, value);
		}

	}

	public String translate(String sent)
	{
		Scanner chop = new Scanner(sent);
		String output ="";
		String[] sentence = sent.split(" ");
		
		for(String x : sentence) {
			if(pairs.containsKey(x)) {
				output+= pairs.get(x) + " ";
				
			}
		}

		return output;
	}

	public String toString()
	{
		return pairs.toString().replaceAll("\\,","\n");
	}
}