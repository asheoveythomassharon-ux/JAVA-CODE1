import java.math.BigInteger;

public class FibonacciSeries {
    public static void main(String[] args) {
        BigInteger first = BigInteger.ZERO;
        BigInteger second = BigInteger.ONE;

        System.out.println("First 100 numbers in the Fibonacci sequence:");

        for (int count = 1; count <= 100; count++) {
            System.out.println(count + ". " + first);

            BigInteger next = first.add(second);
            first = second;
            second = next;
        }
    }
}
