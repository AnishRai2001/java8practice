package pcArry;

public class LeftRotateBy1 {
	public static void main(String[] args) {
		int[]arr= {4,6,2,4};
		int first=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			arr[i-1]=arr[i];
		}
			arr[arr.length-1]=first;
		
	for(int num:arr) {
		System.out.println(num);
	}
		
	}

}