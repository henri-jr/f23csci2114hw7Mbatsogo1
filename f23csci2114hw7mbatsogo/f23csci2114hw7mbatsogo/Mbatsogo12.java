// 76576500
public class Mbatsogo12 {
    public static void main(String[] args) {
        long triangle = 0;
        for (int term = 1; ; term++) {
            triangle += term;
            if (countDivisors(triangle) > 500) {
                System.out.println(triangle);
                return;
            }
        }
    }

    private static int countDivisors(long number) {
        int count = 0;
        for (long divisor = 1; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) {
                count += 2;
                if (divisor * divisor == number) {
                    count--;
                }
            }
        }
        return count;
    }
}
