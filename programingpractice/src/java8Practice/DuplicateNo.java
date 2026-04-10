package java8Practice;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateNo {
	public static void main(String[] args) {
		
	
	List<Integer>l1=Arrays.asList(1,4,8,9,7,7);
	
	Set<Integer>set1=new LinkedHashSet<>();
	
	Set<Integer>set2=l1.stream().filter(n->!set1.add(n)).collect(Collectors.toSet());
	 System.out.println(set2);

}
}