package takeUForward_ARRAYS;

public class LinearSearch {
	public static void main(String[] args) {
		
		int [] arr= {5,8,8,6};
		int target=9;
		
		int index=-1;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target) {
				index=i;
				break;
			}
		}
		if(index !=-1) {
			System.out.println("element  found" + index);
		}
		else {
			System.out.println("element not found");
		}
	}

}
