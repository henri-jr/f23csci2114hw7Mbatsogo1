// 6857
public class Mbatsogo3 {
    public static void main(String[] args) {
        long remaining = 600_851_475_143L;
        long largest = 1;
        for (long factor = 2; factor <= remaining / factor; factor++) {
            while (remaining % factor == 0) {
                largest = factor;
                remaining /= factor;
            }
        }
        System.out.println(Math.max(largest, remaining));
    }
}
