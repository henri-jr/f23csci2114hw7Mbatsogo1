// 25164150
public class Mbatsogo6 {
    public static void main(String[] args) {
        int sum = 0;
        int sumOfSquares = 0;
        for (int number = 1; number <= 100; number++) {
            sum += number;
            sumOfSquares += number * number;
        }
        System.out.println(sum * sum - sumOfSquares);
    }
}
