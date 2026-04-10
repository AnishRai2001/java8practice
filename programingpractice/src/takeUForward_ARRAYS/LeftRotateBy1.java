  package takeUForward_ARRAYS;

public class LeftRotateBy1 {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7};

        int first = arr[0]; //4

        for (int i = 1; i < arr.length; i++) {
            arr[i - 1] = arr[i];
        }

        arr[arr.length - 1] = first;

        // ✅ Print result
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}