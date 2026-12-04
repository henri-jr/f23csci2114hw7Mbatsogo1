// 1366
import java.math.BigInteger;

public class Mbatsogo16 {
    public static void main(String[] args) {
        String digits = BigInteger.valueOf(2).pow(1000).toString();
        int sum = 0;
        for (int index = 0; index < digits.length(); index++) {
            sum += digits.charAt(index) - '0';
        }
        System.out.println(sum);
    }
}
