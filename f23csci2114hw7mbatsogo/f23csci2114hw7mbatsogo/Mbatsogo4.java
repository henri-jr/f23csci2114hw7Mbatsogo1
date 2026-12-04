// 906609
public class Mbatsogo4 {
    public static void main(String[] args) {
        int largest = 0;
        for (int first = 999; first >= 100; first--) {
            for (int second = first; second >= 100; second--) {
                int product = first * second;
                if (product <= largest) {
                    break;
                }
                if (isPalindrome(product)) {
                    largest = product;
                    break;
                }
            }
        }
        System.out.println(largest);
    }

    private static boolean isPalindrome(int number) {
        int reversed = 0;
        for (int digits = number; digits > 0; digits /= 10) {
            reversed = reversed * 10 + digits % 10;
        }
        return reversed == number;
    }
}
