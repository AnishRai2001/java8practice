package programingpractice;

import java.util.Arrays;

public class Anagram {
public static boolean isAnagram(String s1, String s2) {
	if(s1.length()!=s2.length()) {
		return false;
	}
	if(s1==null || s2==null) {
		return false;
	}
	char []a=s1.toCharArray();
	char[]b=s2.toCharArray();
	
	Arrays.sort(a);
	Arrays.sort(b);
	return Arrays.equals(a, b);
}
public static void main(String[]args) {
	String a= "Anish";
	String b="Anish"; 
	System.out.println(isAnagram(a, b));
}
}
