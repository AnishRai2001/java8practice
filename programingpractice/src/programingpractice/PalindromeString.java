
package programingpractice;

public class PalindromeString {
	public static void main(String[] args) {
		
		String s="ulu";
		boolean isPalindrome=true;
		
		int i=0;
		int j=s.length()-1;
		
		while(i<j) {
			if(s.charAt(i)!=s.charAt(j)) {
				isPalindrome=false;
				break;
			}
			i++;
			j--;
		}
		System.out.println(isPalindrome? "palindrome":"not palindrome");
	}
	

}
