// 4613732
public class Mbatsogo2 {
    public static void main(String[] args) {
        int previous = 1;
        int current = 2;
        int sum = 0;
        while (current <= 4_000_000) {
            if (current % 2 == 0) {
                sum += current;
            }
            int next = previous + current;
            previous = current;
            current = next;
        }
        System.out.println(sum);
    }
}
