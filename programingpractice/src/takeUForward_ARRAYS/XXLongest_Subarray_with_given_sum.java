package takeUForward_ARRAYS;

public class XXLongest_Subarray_with_given_sum {
    public static void main(String[] args) {
        int[] arr = {4, 8, 8, 2, 1};
        int key = 11;

        int start = 0, sum = 0, maxLen = 0;

        for (int end = 0; end < arr.length; end++) {
            sum += arr[end];  // expand window

            // shrink window from left if sum > key
            while (sum > key && start <= end) {
                sum -= arr[start];
                start++;
            }

            // check if current window sum == key
            if (sum == key) {
                maxLen = Math.max(maxLen, end - start + 1);
            }
        }

        System.out.println("Length of longest subarray = " + maxLen);
    }
}