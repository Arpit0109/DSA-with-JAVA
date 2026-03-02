
public class Q9_KthLargestOddNum {

    static void largestEle(int l, int r, int k) {
        if (r % 2 == 0) {
            if (k > r - 1) {
                System.out.println(0);
                return;
            }
            System.out.println(r - 1);
            return;
        } else {
            if (k > r) {
                System.out.println(0);
                return;
            }
            System.out.println(r);
            return;
        }
    }

    public static void main(String[] args) {

        largestEle(-3, 3, 1);
    }
}
