package java8Practice;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseString {
	public static void main(String[] args) {
//		String s="Anish";
//		String rev=s.chars().mapToObj(c->String.valueOf((char)c)).reduce("" , (a,b) ->b+a);
//		 System.out.println(rev);
		
//		String s="Anish is my name";
//		String rev=s.chars().map(word->word)
//				.mapToObj(c->String.valueOf((char)c))
//				.reduce("",(a,b)->b+a);
//		System.out.println(rev);
		
		String s="Anish is my name";	
		  String result = Arrays.stream(s.split(" "))
	                .map(word -> word.chars()
	                        .mapToObj(c -> String.valueOf((char) c))
	                        .reduce("", (a, b) -> b + a))   // reverse logic
	                .collect(Collectors.joining(" "));

	        System.out.println(result);
		
		}

}
