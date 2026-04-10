package substring;

public class CountNumberOfSubstring {

	    public static void main(String[] args) {
	        String s = "abc";

	        int n = s.length();
	        int total = n * (n + 1) / 2;

	        System.out.println("Total substrings: " + total);
	    }

    }