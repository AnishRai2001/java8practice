package java8Pc;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class SecondHighestOccurance {
	public static void main(String[] args) {
		String s="AAABBC";
		Map<Character,Long>map1=s.chars().mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(c->(char)c,Collectors.counting()));

		Optional<Map.Entry<Character, Long>> secondOccurrence =
		        map1.entrySet()
		                .stream()
		                .sorted(Comparator.comparing(Map.Entry::getValue, Comparator.reverseOrder()))
		                .skip(1)
		                .findFirst();
		System.out.println(secondOccurrence);
	}

}
