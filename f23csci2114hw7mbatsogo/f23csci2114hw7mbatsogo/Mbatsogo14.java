// 837799
public class Mbatsogo14 {
    public static void main(String[] args) {
        int limit = 1_000_000;
        int[] lengths = new int[limit];
        lengths[1] = 1;
        int longestStart = 1;

        for (int start = 2; start < limit; start++) {
            long value = start;
            int steps = 0;
            // Earlier starting values already have a cached chain length.
            while (value >= start) {
                if (value % 2 == 0) {
                    value /= 2;
                } else {
                    value = 3 * value + 1;
                }
                steps++;
            }
            lengths[start] = steps + lengths[(int) value];
            if (lengths[start] > lengths[longestStart]) {
                longestStart = start;
            }
        }
        System.out.println(longestStart);
    }
}
