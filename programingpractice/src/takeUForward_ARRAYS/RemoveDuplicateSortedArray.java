package takeUForward_ARRAYS;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicateSortedArray {
	public static void main(String[] args) {
		int [] arr= {4,8,8,9};
		
		Set<Integer>set1=new LinkedHashSet<>();
		Set<Integer>set2=Arrays.stream(arr).boxed().filter(e->set1.add(e)).collect(Collectors.toSet());
		
		Arrays.stream(arr)
	      .boxed()
	      .collect(Collectors.toCollection(LinkedHashSet::new));
		
		System.out.println(set2);
		
		//when using collectors.toset use boxed
	}

}
