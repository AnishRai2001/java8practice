package java8Pc;

import java.util.Map;
import java.util.stream.Collectors;

public class NonRepeatingCharacter {
	public static void main(String[] args) {
		
		String s="Abbccc";

		 Character result =s.chars()//convert String to intStream
						.mapToObj(c->(char)c)//convert int to character stream
						.collect(Collectors.groupingBy(c->c,
								Collectors.counting())) //store the frequency
.entrySet()
.stream()
.filter(e -> e.getValue() == 1)
.map(Map.Entry::getKey)
.findFirst()
.orElse(null);
				System.out.println(result);
		
	
	}

}
