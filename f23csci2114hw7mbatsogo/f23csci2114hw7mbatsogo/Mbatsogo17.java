// 21124
public class Mbatsogo17 {
    public static void main(String[] args) {
        int total = 0;
        for (int number = 1; number <= 1000; number++) {
            total += letterCount(number);
        }
        System.out.println(total);
    }

    private static final String[] BELOW_TWENTY = {
        "", "one", "two", "three", "four", "five", "six", "seven",
        "eight", "nine", "ten", "eleven", "twelve", "thirteen",
        "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"
    };

    private static final String[] TENS = {
        "", "", "twenty", "thirty", "forty", "fifty",
        "sixty", "seventy", "eighty", "ninety"
    };

    private static int letterCount(int number) {
        if (number == 1000) {
            return "onethousand".length();
        }
        if (number >= 100) {
            int count = BELOW_TWENTY[number / 100].length() + "hundred".length();
            int remainder = number % 100;
            if (remainder != 0) {
                count += "and".length() + letterCount(remainder);
            }
            return count;
        }
        if (number >= 20) {
            return TENS[number / 10].length() + BELOW_TWENTY[number % 10].length();
        }
        return BELOW_TWENTY[number].length();
    }
}
