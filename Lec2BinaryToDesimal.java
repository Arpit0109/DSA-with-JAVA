
public class Lec2BinaryToDesimal {

    public static void BianarytoDec(int n) {
        int lastDigit = 0;
        int count = 0;
        int desimal = 0;
        while (n > 0) {
            lastDigit = n % 10;
            desimal = desimal + (lastDigit * ((int) Math.pow(2, count)));
            count++;
            n /= 10;

        }
        System.out.println(desimal);
    }

    public static void DesToBi(int n) {
        int lastDigit = 0;
        int bin = 0;
        int count = 0;
        while (n > 0) {
            lastDigit = n % 2;
            n /= 2;
            bin = bin + (lastDigit * (int) Math.pow(10, count));
            count++;

        }
        System.out.println(bin);
    }

    public static void main(String[] args) {

        // BianarytoDec(0010);
        // DesToBi(1);
    }
}
