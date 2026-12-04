// 104743
public class Mbatsogo7 {
    public static void main(String[] args) {
        int count = 0;
        int candidate = 1;
        while (count < 10_001) {
            candidate++;
            if (isPrime(candidate)) {
                count++;
            }
        }
        System.out.println(candidate);
    }

    private static boolean isPrime(int number) {
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
