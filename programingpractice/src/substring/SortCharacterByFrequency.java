package substring;

import java.util.Map;
import java.util.stream.Collectors;

public class SortCharacterByFrequency {
	public static void main(String[] args) {
		
		String s = "trreee";
		String result = s.chars()
		        .mapToObj(c -> (char) c)
		        .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
		        .entrySet()
		        .stream()
		        .sorted(Map.Entry.<Character, Long>comparingByValue().reversed())
		        .map(e -> String.valueOf(e.getKey()).repeat(e.getValue().intValue()))
		        .collect(Collectors.joining());
System.out.println(result);
	}

}
