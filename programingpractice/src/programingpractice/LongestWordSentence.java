package programingpractice;

public class LongestWordSentence {
public static void main(String[] args) {
	String str="Anish is my name";
	String [] words=str.trim().split("\\s");
	String longest="";
	for(String word:words) {
		if(word.length()>longest.length()) {
			longest=word;
		}
		
	}
	System.out.println(longest);
}
}
