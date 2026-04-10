package programingpractice;

import java.util.HashMap;
import java.util.Map;

public class MaxRepeatingChar {

    public static void maxRepeatingChar(String str) {
	  Map<Character, Integer> map = new HashMap<>();

      // Count frequency (normal for loop)
      for (int i = 0; i < str.length(); i++) {
          char ch = str.charAt(i);
          map.put(ch, map.getOrDefault(ch, 0) + 1);
      }
      char maxChar=0;
      int maxcount=0;
      
      for (int i = 0; i < str.length(); i++) {
          char ch = str.charAt(i);
          int count=map.get(ch);
          
          if(count>maxcount) {
        	  maxcount=count;
        	  maxChar=ch;
        	  
          } 
}
      System.out.println("Max repeated character: " + maxChar + " (" + maxcount + " times)");
    }
    public static void main(String[] args) {
		maxRepeatingChar("programing");
	}
}
    
