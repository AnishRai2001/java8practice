package takeUForward_ARRAYS;

public class Arrays_Sorted {
	public static boolean isSorted(int [] arr) {
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<arr[i-1]) {
				return false;
			}
		}
		return true;
	}
public static void main(String[] args) {
	int []arr= {4,6,10,11};
	System.out.println(isSorted(arr));
	
}
}
