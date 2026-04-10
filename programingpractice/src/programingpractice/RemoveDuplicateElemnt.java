package programingpractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicateElemnt {
	public static void main(String[] args) {
		
		List<Integer>list=Arrays.asList(1,4,1,4,8,8);
		List<Integer>listnew=list.stream().distinct().collect(Collectors.toList());
		System.out.println(listnew);
		
	}

}
