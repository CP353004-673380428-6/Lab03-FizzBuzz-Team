public class FizzBuzz {
    public static String format(int n) {
        boolean isFizz = Fizz.isMultipleOf3(n);
        boolean isBuzz = Buzz.isMultipleOf5(n);

        if (isFizz && isBuzz) {
            return "FizzBuzz";
        }
        if (isFizz) {
            return "Fizz";
        }
        if (isBuzz) {
            return "Buzz";
        }
        return String.valueOf(n);
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(format(i));
        }
    }
}
