package pcArry;

public class FIndMissingNo {
	public static void main(String[] args) {
		int arr []= {1,2,3,5};
		
		int n=arr.length+1;
		int expeectedSum=n*(n+1)/2;
		int sum=0;
		
		for(int num:arr) {
			sum=num+sum;
		}
		System.out.println("missingNo="+(expeectedSum-sum));
	}

}
