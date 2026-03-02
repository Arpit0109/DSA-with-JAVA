
public class Lec2Functions {

    public static int fact(int n) {

        int fact = 1;
        if (n == 0 || n == 1) {

            return 1;

        }
        for (int i = n; i >= 1; i--) {

            fact *= i;
        }
        return fact;

    }

    public static int bionomial(int n, int r) {

        int bio = fact(n) / (fact(r) * fact(n - r));

        return bio;
    }

    public static boolean is_prime(int n) {

        boolean is_prime = true;

        for (int i = 2; i <= Math.sqrt(n); i++) {

            if (n % i == 0) {
                is_prime = false;
                break;
            }

        }
        return is_prime;
    }

    public static void prime_in_range(int range) {

        for (int i = 2; i <= range; i++) {

            if (is_prime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    public static boolean Ispalindrown(int n) {
        boolean is_palidrome = false;

        int rev = 0;
        int pow = 0;
        int temp = n;

        while (n > 0) {
            int lastDigit = n % 10;

            rev = rev * 10 + lastDigit;
            pow++;
            n /= 10;

        }
        if (temp == rev) {
            is_palidrome = true;
        }

        return is_palidrome;

    }

    public static void main(String[] args) {

        // System.out.println(bionomial(10, 2));
        // System.out.println(Prime_in_range(10));
        // System.out.println(prime_in_range(10));
        // prime_in_range(20);
        // System.out.println(121 % 10);
        System.out.println(Ispalindrown(122));
    }
}
