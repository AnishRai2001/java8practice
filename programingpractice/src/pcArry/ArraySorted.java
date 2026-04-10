package pcArry;

public class ArraySorted {
	
		public static boolean isArraySorted(int arr[]) {
			for(int i=1;i<arr.length;i++) {
				if(arr[i]<arr[i-1]) {
					return  false;
				}
			}
			
				 return true;
			
			
		}
		public static void main(String[] args) {
			
			int [] arr= {4,7,6,9};
			System.out.println(isArraySorted(arr));
	}
		

}
