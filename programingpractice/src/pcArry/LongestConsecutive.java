package pcArry;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutive {
    public static void main(String[] args) {
        
        int[] arr = {200, 4, 1, 2, 3, 100};
        
        Set<Integer> set = new HashSet<>();
        
        // Step 1: Add all elements to set
        for (int num : arr) {
            set.add(num);
        }
        
        int maxLength = 0;
        
        // Step 2: Find longest sequence
        for (int num : set) {
            
            // Start only if it's the first element of sequence
            if (!set.contains(num - 1)) {
                
                int currentNum = num;
                int count = 1;
                
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    count++;
                }
                
                maxLength = Math.max(maxLength, count);
            }
        }
        
        System.out.println(maxLength); // Output: 4
    }
}