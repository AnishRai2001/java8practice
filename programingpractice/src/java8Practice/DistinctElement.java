package java8Practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class DistinctElement {
	public static void main(String[] args) {
		List<Integer> l1 = Arrays.asList(4, 6, 7, 8, 9,9);
	//	Integer first=l1.stream().distinct().findFirst().orElse(null);
		List<Integer>first=l1.stream().distinct().collect(Collectors.toList());
		System.out.println(first);
	
	}

}
