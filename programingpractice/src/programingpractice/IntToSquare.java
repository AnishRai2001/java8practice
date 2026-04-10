package programingpractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class IntToSquare {
	public static void main(String[] args) {
		
	
	List<Integer>list=Arrays.asList(1,8,10,89,4,60);
	List<Integer>converList=list.stream().map(n-> n*n).collect(Collectors.toList());
	System.out.println(converList);
}

}
