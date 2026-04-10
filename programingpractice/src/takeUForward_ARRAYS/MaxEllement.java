package takeUForward_ARRAYS;

import java.util.Arrays;
import java.util.Comparator;

public class MaxEllement {
	public static void main(String[] args) {
		int [] arr= {4,10,12,18};
		
//		int maxELement=Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).findFirst().get();
//		System.out.println(maxELement);
		
		int maxElement=Arrays.stream(arr).max().getAsInt();
		System.out.println(maxElement);
	}

}
