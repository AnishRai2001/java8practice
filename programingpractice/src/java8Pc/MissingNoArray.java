package java8Pc;

public class MissingNoArray {
	public static void main(String[] args) {
		
		int [] arr= {1,3,5,4};
		int length=arr.length+1;
		
		int expectedSum=length*(length+1)/2;
		int actualsum=0;
		
		for(int num:arr) {
			actualsum=num+actualsum;
		}
		System.out.println("expectedSum=" + (expectedSum-actualsum));
	}

}
