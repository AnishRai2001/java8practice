package takeUForward_ARRAYS;

public class Move0ToEnd {
	public static void main(String[] args) {
		
		int [] arr= {0,0,1,5,6};
		for(int i=0,j=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j++;
			}
		}
		for(int num:arr) {
			System.out.println(num);
		}
		
	}

}
