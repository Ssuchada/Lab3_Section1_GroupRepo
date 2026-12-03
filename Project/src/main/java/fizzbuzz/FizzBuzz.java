package fizzbuzz;
public class FizzBuzz {
    public static String convert(int n) {
        boolean fizz = isMultipleOf(n, 3);
        boolean buzz = isMultipleOf(n, 5);
        if (fizz && buzz) return "FizzBuzz";
        if (fizz) return "Fizz";
        if (buzz) return "Buzz";
        return String.valueOf(n);
    }

    private static boolean isMultipleOf(int n, int divisor) {
        return n % divisor == 0;
    }

}