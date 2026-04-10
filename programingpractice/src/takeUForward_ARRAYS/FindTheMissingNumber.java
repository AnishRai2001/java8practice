package takeUForward_ARRAYS;

public class FindTheMissingNumber {
	public static void main(String[] args) {
		int [] arr= {1,2,3,5};
		
		int n=arr.length+1;
		int expectedsum=n*(n+1)/2;
		int Actualsum=0;
		
		for(int num:arr) {
			Actualsum=Actualsum+num;
		}
		System.out.println("missing no="+ (expectedsum-Actualsum));
	}

}
