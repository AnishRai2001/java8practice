package programingpractice;

public class FindVowel {
	public static void findVowel(String str) {
	int count =0;
String	vowel=str.toLowerCase();
for(int i=0;i<=str.length()-1;i++) {
	char ch=str.charAt(i);
	if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
		count++;
		System.out.println(ch);
	}
	
			
}
System.out.println("Number of vowels: " + count);


	}
	public static void main(String[] args) {
		  findVowel("Hello World");
	}
	}


