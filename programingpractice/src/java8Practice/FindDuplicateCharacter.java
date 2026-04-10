package java8Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class FindDuplicateCharacter {
	public static void main(String[] args) {
		
		String s="Swissi";
		
		Map<Character,Long>map=s.chars()
				.mapToObj(c->(char)c)
				.collect(Collectors.groupingBy(c->(char)c,Collectors.counting()));
		System.out.println(map);
		
		Optional<Map.Entry<Character, Long>>findDuplicate=map.entrySet().stream().filter(e->e.getValue()>1).skip(1).findFirst();
		System.out.println(findDuplicate);
	
		
	}

}
