package pcArry;

public class LinearSearch {
	public static void main(String[] args) {
		
		int[] arr= {4,7,8,9};
		int index=-1;
		
		int left=0;
		int right=arr.length-1;
		int target=8;
		
	
		
		while(left<right) {
			int mid=left+(right-left)/2;
			
			if(arr[mid]==target) {
				
				index=mid;
				break;
			}
			else if(arr[mid]<target) {
			left=mid+1;
			}
			else {
				right=mid-1;
			}
		}
		 System.out.println(index);
	}

}
