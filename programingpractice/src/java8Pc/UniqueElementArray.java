package java8Pc;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;


public class UniqueElementArray {
	public static void main(String[] args) {
		int [] arr= {1,1,2,3,3,4};
		Map<Integer,Long>Map1=
				Arrays.stream(arr)
				.boxed()
				.collect(Collectors.groupingBy(c->c,Collectors.counting()));
		System.out.println(Map1);
		Map1.entrySet().stream().filter(e->e.getValue()==1)
		.forEach(e -> System.out.println(e.getKey()));
		
	}

}
