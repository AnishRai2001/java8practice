package java8Pc;

import java.util.Map;
import java.util.stream.Collectors;

public class FindDuplicate {
	public static void main(String[] args) {
		String s="Swiss";
		Map<Character,Long>map1=s.chars().mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(c->(char)c,Collectors.counting()));

		map1.entrySet()
	.stream()
	.filter(e->e.getValue()>1)
	.map(Map.Entry::getKey)
	.forEach(System.out::println);
	}

}
