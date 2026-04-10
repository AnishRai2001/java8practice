package programingpractice;

import java.util.Arrays;

public class CountWordinSentence {
	public static void main(String[] args) {
	String str="anish is my name";
//	String [] word=str.trim().split("\\s+");
//	int count=word.length
//			;
//	System.out.println(count);
//	}
	
	Long count=Arrays.stream(str.trim().split("\\s+")).count();
	System.out.println(count);
	}
}
