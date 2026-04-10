package programingpractice;
public class PrimeNumber {

    public static void printPrimes(int start, int end) {
        System.out.print("Prime numbers between " + start + " and " + end + ": ");

        for (int i = start; i <= end; i++) {
            boolean isPrime = true;

            if (i <= 1) continue; // skip 0 and 1

            for (int j = 2; j <= i / 2; j++) { // normal for loop
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {
        printPrimes(1, 20);
    }
}
