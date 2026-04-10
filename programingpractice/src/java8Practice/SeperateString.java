package java8Practice;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SeperateString {
	public static void main(String[] args) {
		String s="Anish123";
		String alphabet=s.chars().filter(Character::isLetter)
				.mapToObj(c->String.valueOf((char)c))
.reduce("",(a,b)->b+a);
		System.out.println(alphabet);
	
	}

}
