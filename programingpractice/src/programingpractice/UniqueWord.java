package programingpractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class UniqueWord {
	public static void main(String[] args) {
		
	
	String str="java is easy and java is powerful";
	List<String>list=Arrays.stream(str.split("\\s"))
			.distinct()
			.collect(Collectors.toList());
	System.out.println(list);
	}
}
