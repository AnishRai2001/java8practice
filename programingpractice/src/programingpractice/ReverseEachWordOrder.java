package programingpractice;

public class ReverseEachWordOrder {
	public static String reverseWord(String str) {
        String[] words = str.split(" "); // split string by spaces
        String result = "";
        for (int i = 0; i < words.length; i++) {
        	result=result+reverseWord(words[i]);
        	if(i!=words.length-1) {
        		result +=" ";
        	}
        	
        }
        return result;
	}

}
