package takeUForward_ARRAYS;

import java.util.*;

public class LongestConsecutive {
    public static void main(String[] args) {

        int[] nums = {100, 4, 200, 1, 3, 2};

        Set<Integer> set = new HashSet<>();

        // Step 1: Add elements to HashSet
        for (int num : nums) {
            set.add(num);
        }

        int maxLength = 0;

        // Step 2: Find longest sequence
        for (int num : set) {

            // Check if it is starting point
            if (!set.contains(num - 1)) {

                int currentNum = num;
                int count = 1;

                // Expand sequence
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    count++;
                }

                maxLength = Math.max(maxLength, count);
            }
        }

        // Output result
        System.out.println("Longest Consecutive Length: " + maxLength);
    }
}