
import java.util.LinkedList;
import java.util.Stack;

public class Lec15_Stack_Q2 {

    static boolean isPalindrome(LinkedList<Character> ll) {

        Stack<Character> s = new Stack<>();
        int mid = (ll.size() / 2);

        for (int i = 0; i < mid; i++) {
            s.push(ll.get(i));
        }
        System.out.println(s);
        if (ll.size() % 2 == 0) {
            for (int i = mid; i < ll.size(); i++) {

                if (s.peek() != ll.get(i)) {
                    return false;
                }
                s.pop();

            }
        } else {
            for (int i = mid + 1; i < ll.size(); i++) {

                if (s.peek() != ll.get(i)) {
                    return false;
                }
                s.pop();

            }
        }
        return true;
    }

    static String decodeAStr(String str) {

        Stack<String> s = new Stack<>();
        Stack<Integer> nums = new Stack<>();
        int k = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isDigit(ch)) {
                k = k * 10 + (ch - '0');
            } else if (ch == '[') {
                nums.push(k);
                s.push("[");
                k = 0;
            } else if (ch == ']') {

                String prev = new String("");
                while (!s.peek().equals("[")) {
                    prev = s.pop() + prev;
                }
                s.pop();
                int num = nums.peek();
                nums.pop();
                StringBuilder curr = new StringBuilder("");
                for (int j = 0; j < num; j++) {
                    curr.append(prev);
                }
                s.push(curr.toString());

            } else {
                s.push(String.valueOf(ch));
            }

        }

        String result = new String("");
        while (!s.isEmpty()) {
            result = s.pop() + result;
        }

        return result;
    }

    static int trapingRainWater(int[] arr) {
        Stack<Integer> s = new Stack<>();
        int rMax[] = new int[arr.length];
        int lMax[] = new int[arr.length];

        rMax[arr.length - 1] = arr[arr.length - 1];
        s.push(arr.length - 1);
        for (int i = arr.length - 2; i >= 0; i--) {
            int curr = arr[i];
            while (!s.isEmpty() && curr >= arr[s.peek()]) {
                s.pop();
            }
            if (s.isEmpty()) {
                rMax[i] = arr[i];
            } else {
                if (curr >= rMax[i + 1]) {
                    rMax[i] = arr[s.peek()];

                } else {
                    rMax[i] = rMax[i + 1];

                }
            }
            s.push(i);

        }
        s = new Stack<>();
        s.push(0);
        lMax[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i];
            while (!s.isEmpty() && curr >= arr[s.peek()]) {
                s.pop();
            }
            if (s.isEmpty()) {
                lMax[i] = arr[i];
            } else {
                if (curr >= lMax[i - 1]) {
                    lMax[i] = arr[s.peek()];

                } else {
                    lMax[i] = lMax[i - 1];

                }
            }
            s.push(i);

        }

        int vol = 0;
        for (int i = 0; i < arr.length; i++) {
            int tp = Math.min(rMax[i], lMax[i]);
            int wt = tp - arr[i];
            vol += wt;

        }
        return vol;

    }

    public static void main(String[] args) {
        // LinkedList<Character> ll = new LinkedList<>(Arrays.asList('a', 'b', 'c', 'c', 'b', 'a', 'a'));

        // System.out.println(isPalindrome(ll));
        // String s = "3[b2[v]]L";
        // System.out.println(decodeAStr(s));
        int[] arr = {7, 0, 4, 2, 5, 0, 6, 4, 0, 5};

        System.out.println(trapingRainWater(arr));

    }
}
