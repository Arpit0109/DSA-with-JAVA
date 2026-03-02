
public class Lec10_Recursion {

    static int factorial(int n) {
        if (n == 1 || n == 0) {
            return 1;
        }
        return n * factorial(n - 1);

    }

    public static void print1ToN(int n) {
        if (n == 0) {
            return;
        }
        System.out.print(n + " ");
        print1ToN(n - 1);
    }

    public static void fibonachi(int n) {
        int a = 0, b = 1, c = 0;
        int i = 0;
        System.out.print(0 + " ");
        System.out.print(1 + " ");
        while (i < n) {
            c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
            i++;

        }

    }

    public static int fibonachi_recursion(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        return fibonachi_recursion(n - 1) + fibonachi_recursion(n - 2);
    }

    public static boolean ArrayIsSorted(int arr[], int i) {

        if (i == arr.length - 1) {
            return true;
        }

        if (arr[i] > arr[i + 1]) {
            return false;
        }

        return ArrayIsSorted(arr, i + 1);
    }

    public static int pow(int x, int n) {
        if (n == 0) {
            return 1;
        }

        return x * pow(x, n - 1);
    }

    public static int Tiling_Problem(int col) {
        if (col == 0 || col == 1) {
            return 1;
        }

        return (Tiling_Problem(col - 1) + Tiling_Problem(col - 2));
    }

    public static void Remove_Dublicate(String str) {
        StringBuilder sb = new StringBuilder(str);
        for (int i = 0; i < sb.length() - 1; i++) {
            for (int j = i + 1; j < sb.length(); j++) {

                if (sb.charAt(i) == sb.charAt(j)) {
                    sb.deleteCharAt(j);
                    j--;
                }
            }

        }
        System.out.println(sb);
    }

    public static void Remove_Dublicate_Recursion(String str, int idx, StringBuilder newStr, boolean map[]) {
        if (idx == str.length()) {
            System.out.println(newStr);
            return;
        }
        char curChar = str.charAt(idx);

        if (map[curChar - 'a'] == true) {
            Remove_Dublicate_Recursion(str, idx + 1, newStr, map);
        } else {
            map[curChar - 'a'] = true;
            Remove_Dublicate_Recursion(str, idx + 1, newStr.append(curChar), map);
        }
    }

    public static int Friends_Pairing(int n) {
        if (n == 1 || n == 2) {
            return n;
        }
        return Friends_Pairing(n - 1) + ((n - 1) * Friends_Pairing(n - 2));
    }

    public static void Binary_String(int n, int lp, String str) {

        if (n == 0) {
            System.out.println(str);
            return;
        }

        Binary_String(n - 1, 0, str + "0");
        if (lp == 0) {
            Binary_String(n - 1, 1, str + "1");
        } 
    }

    public static void main(String[] args) {

        // System.out.println(factorial(4));
        // print1ToN(5);
        // fibonachi(5);
        // System.out.println(fibonachi_recursion(26));
        // int arr[] = {1, 2, 6, 4};
        // System.out.println(ArrayIsSorted(arr, 0));
        // System.out.println(pow(2, 5));
        // System.out.println(Tiling_Problem(10));
        // Remove_Dublicate("aaab");
        // Remove_Dublicate_Recursion("appnacollege", 0, new StringBuilder(""), new boolean[26]);
        // System.out.println(Friends_Pairing(3));
        Binary_String(3, 0, "");
    }
}
