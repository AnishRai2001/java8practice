 package programingpractice;

import java.util.Arrays;

public class ThirdHighestInteger {
	 public static Integer thirdHighest(int[]arr) {
		 return Arrays.stream(arr)
				 .distinct()
				 .boxed()
				 .sorted((a,b)->b-a) 
				 .skip(2)
				 .findFirst()
				 .orElse(null);
	 }
	 public static void main(String[] args) {
		int [] arr= {10,50,70,80,70};
		System.out.println(thirdHighest(arr));
	}
}
