package takeUForward_ARRAYS;

public class MaxConsecutive1 {
	public static void main(String[] args) {
		int [] arr= {4,8,9,1,1,1};
		
		int maxCount=0;
		int count=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==1) {
				count++;
				maxCount=Math.max(maxCount, count);
			}
			else {
				count=0;
			}
			
		}
		System.out.println(maxCount);
	}

}
