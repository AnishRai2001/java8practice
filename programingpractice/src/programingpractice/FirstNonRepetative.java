package programingpractice;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepetative {

     public static Character getFirstNonRepeatingChar(String str) {

        Map<Character , Integer> map = new HashMap<>();

        // Step 1: Count frequencies
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Find first character with count == 1
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(map.get(ch) == 1) {
                return ch; // return first non-repeated char
            }
        }

        return null; // none found
     }

     public static void main(String[] args) {
        System.out.println(getFirstNonRepeatingChar("swiss"));
     }
}
