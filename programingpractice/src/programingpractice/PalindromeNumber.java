package programingpractice;

public class PalindromeNumber {
	public static void main(String[] args) {
		int num=121;
		int temp=num;
		
		int rev=0;
		while(num >0) {
			int r=num %10;  //1
			 rev=rev*10+r;//1
			 num=num/10;//12
		}
		if(temp==rev) {
			System.out.println("Palindrome");
		}
	}

}
