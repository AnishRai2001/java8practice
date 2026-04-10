package takeUForward_ARRAYS;

import java.util.Arrays;
import java.util.Comparator;

public class SecondMax {
	public static void main(String[] args) {
		int [] arr= {4,10,12,18};
		
		int maxELement=Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(maxELement);
	}

}
