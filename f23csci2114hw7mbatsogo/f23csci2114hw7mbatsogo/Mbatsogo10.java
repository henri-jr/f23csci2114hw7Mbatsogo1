// 142913828922
public class Mbatsogo10 {
    public static void main(String[] args) {
        int limit = 2_000_000;
        boolean[] composite = new boolean[limit];
        long sum = 0;
        for (int number = 2; number < limit; number++) {
            if (composite[number]) {
                continue;
            }
            sum += number;
            if (number <= (limit - 1) / number) {
                for (int multiple = number * number; multiple < limit; multiple += number) {
                    composite[multiple] = true;
                }
            }
        }
        System.out.println(sum);
    }
}
