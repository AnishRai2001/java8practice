package programingpractice;

public class BinarySearch {
	public static void main(String[] args) {
		int [] arr= {10,20,30,40,60,90};
		int start=0;
		int end=arr.length-1;
		int target=30;
		
		while(start<=end) {
			int mid=start+(start+end)/2;
			
			if(arr[mid]==target) {
				System.out.println("Element found at index: " + mid);
                return;
			}
			else if(arr[mid]<target) {
				start=mid+1;
			}
			else {
				end=mid-1;
			}
		}
	}

}
