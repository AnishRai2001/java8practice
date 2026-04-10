package programingpractice;

public class SecondLargestElemntArray {
	public static void main(String[] args) {
		
		int[] arr= {10,20,30,10,90};
		
		int firsthighest=0;
		int secondhighest=0;
		
		for(int num:arr) {
			if (num>firsthighest) {
				secondhighest=firsthighest;
				firsthighest=num;
			}
			else if(num > secondhighest && num!=firsthighest) {
				secondhighest=num;
			}
		}
		System.out.println(secondhighest);
	}

}
