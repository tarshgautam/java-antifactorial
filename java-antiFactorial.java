import java.math.BigInteger;
import java.util.Scanner;

class AntiFactorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x: ");
        String input = sc.nextLine().trim();

        try {
            BigInteger x = new BigInteger(input);

            if (x.equals(BigInteger.ONE)) {
                System.out.println("y = 0 or 1 (since 0! = 1 and 1! = 1)");
            } else {
                int y = antiFactorial(x);
                System.out.println("y = " + y + " (because " + y + "! = " + x + ")");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid integer only.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }

    public static int antiFactorial(BigInteger x) {
        if (x.compareTo(BigInteger.ONE) < 0) {
            throw new IllegalArgumentException(x + " is not a valid factorial (must be >= 1).");
        }

        if (x.equals(BigInteger.ONE)) {
            return 1;
        }

        int divisor = 2;
        BigInteger current = x;

        while (current.compareTo(BigInteger.ONE) > 0) {
            BigInteger bigDivisor = BigInteger.valueOf(divisor);
            BigInteger[] divAndRem = current.divideAndRemainder(bigDivisor);

            if (!divAndRem[1].equals(BigInteger.ZERO)) {
                throw new IllegalArgumentException(x + " is NOT a factorial.");
            }

            current = divAndRem[0];
            divisor++;
        }

        return divisor - 1;
    }
}