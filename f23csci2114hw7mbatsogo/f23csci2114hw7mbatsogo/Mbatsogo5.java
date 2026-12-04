// 232792560
public class Mbatsogo5 {
    public static void main(String[] args) {
        long multiple = 1;
        for (int number = 2; number <= 20; number++) {
            multiple = multiple / gcd(multiple, number) * number;
        }
        System.out.println(multiple);
    }

    private static long gcd(long first, long second) {
        while (second != 0) {
            long remainder = first % second;
            first = second;
            second = remainder;
        }
        return first;
    }
}
