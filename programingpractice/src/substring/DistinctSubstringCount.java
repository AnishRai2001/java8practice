package substring;

import java.util.HashSet;

public class DistinctSubstringCount {
    public static void main(String[] args) {
        String s = "abcabc";
        System.out.println(countDistinct(s));
    }

    public static int countDistinct(String s) {
        int left = 0, count = 0;
        HashSet<Character> set = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {

            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(s.charAt(right));

            count += (right - left + 1); // important line
        }

        return count;
    }
}