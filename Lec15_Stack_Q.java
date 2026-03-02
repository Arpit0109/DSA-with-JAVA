
import java.util.Stack;

public class Lec15_Stack_Q {

    static void pushAtBtm(Stack<Integer> s, int data) {
        if (s.isEmpty()) {
            s.push(data);
            return;
        }
        int top = s.pop();
        pushAtBtm(s, data);
        s.push(top);
    }

    static String revStr(String str) {
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            s.push(str.charAt(i));
        }
        StringBuilder result = new StringBuilder("");
        while (!s.isEmpty()) {
            char curr = s.pop();
            result.append(curr);
        }
        str = result.toString();

        return str;
    }

    static void revStack(Stack<Integer> s) {
        // if (s.isEmpty()) {
        //     return;
        // }
        // ArrayList<Integer> data = new ArrayList<>();
        // while (!s.isEmpty()) {
        //     data.add(s.pop());
        // }

        // for (int i = 0; i < data.size(); i++) {
        //     s.push(data.get(i));
        // }
        if (s.isEmpty()) {
            return;
        }

        int last = s.pop();
        revStack(s);
        pushAtBtm(s, last);

    }

    static void stockSpan(int stocks[], int span[]) {
        Stack<Integer> s = new Stack<>();
        span[0] = 1;
        s.push(0);
        for (int i = 1; i < stocks.length; i++) {

            int curr = stocks[i];
            while (!s.isEmpty() && curr >= stocks[s.peek()]) {
                s.pop();
            }
            if (s.isEmpty()) {
                span[i] = i + 1;

            } else {

                span[i] = i - s.peek();
            }

            s.push(i);
        }
    }

    static void NxtGreaterEle(int ele[], int nextG[]) {
        Stack<Integer> s = new Stack<>();

        s.push(ele[ele.length - 1]);
        nextG[ele.length - 1] = -1;
        for (int i = ele.length - 2; i >= 0; i--) {

            int curr = ele[i];
            while (!s.isEmpty() && curr >= s.peek()) {
                s.pop();
            }
            if (s.isEmpty()) {
                nextG[i] = -1;
            } else {
                nextG[i] = s.peek();
            }
            s.push(ele[i]);
        }

    }

    static boolean validParenthesis(String str) {
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '(' || str.charAt(i) == '{' || str.charAt(i) == '[') {
                s.push(str.charAt(i));
            } else {
                if (str.charAt(i) == ')' && s.peek() == '(') {
                    s.pop();
                } else if (str.charAt(i) == '}' && s.peek() == '{') {
                    s.pop();
                } else if (str.charAt(i) == ']' && s.peek() == '[') {
                    s.pop();
                }
            }

        }
        if (s.isEmpty()) {
            return true;
        }
        return false;

    }

    static boolean dublicateParentheses(String str) {
        Stack<Character> s = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ')') {

                s.push(ch);
            } else {
                int cnt = 0;
                while (s.peek() != '(') {

                    s.pop();
                    cnt++;
                }

                s.pop();
                if (cnt == 0) {
                    return true;
                }
            }

        }
        return false;

    }

    static int maxAreaofReactangle(int[] height) {
        int[] rightMax = new int[height.length];
        int[] leftMax = new int[height.length];
        for (int i = 0; i < height.length; i++) {
            int curr = height[i];
            int rWidth = 0;
            int j;
            for (j = i + 1; j < height.length; j++) {
                if (curr <= height[j]) {
                    rWidth++;
                } else {
                    rightMax[i] = rWidth;
                    break;
                }
            }
            if (j == height.length) {
                rightMax[i] = rWidth;
            }
        }

        for (int i = height.length - 1; i >= 0; i--) {
            int curr = height[i];
            int lWidth = 0;
            int j;
            for (j = i - 1; j >= 0; j--) {
                if (curr <= height[j]) {
                    lWidth++;
                } else {
                    leftMax[i] = lWidth;
                    break;
                }
            }
            if (j == 0) {
                leftMax[i] = lWidth;
            }
        }

        int maxArea = Integer.MIN_VALUE;
        for (int i = 0; i < height.length; i++) {

            int w = leftMax[i] + rightMax[i] + 1;
            int area = w * height[i];
            maxArea = Math.max(maxArea, area);

        }
        return maxArea;
    }

    static int maxAreaofReactangleStack(int[] height) {
        Stack<Integer> s = new Stack<>();
        int[] rightMax = new int[height.length];
        int[] leftMax = new int[height.length];

        s.push(height.length - 1);
        rightMax[height.length - 1] = 0;
        for (int i = height.length - 2; i >= 0; i--) {
            int curr = height[i];
            int w = 0;
            while (!s.isEmpty() && curr <= height[s.peek()]) {

                s.pop();
            }
            if (s.isEmpty()) {

                rightMax[i] = height.length - 1 - i;
            } else {

                rightMax[i] = s.peek() - i - 1;
            }

            s.push(i);
        }

        while (!s.isEmpty()) {
            s.pop();
        }

        leftMax[0] = 0;

        for (int i = 1; i < height.length; i++) {
            int curr = height[i];
            int w = 0;
            while (!s.isEmpty() && curr <= height[s.peek()]) {
                s.pop();

            }

            if (s.isEmpty()) {

                leftMax[i] = i;
            } else {

                leftMax[i] = i - s.peek() - 1;
            }

            s.push(i);
        }

        int maxArea = Integer.MIN_VALUE;
        for (int i = 0; i < height.length; i++) {

            int w = leftMax[i] + rightMax[i] + 1;
            int area = w * height[i];
            maxArea = Math.max(maxArea, area);

        }
        return maxArea;

    }

    public static void main(String[] args) {
        // Stack<Integer> s = new Stack<>();

        // s.push(1);
        // s.push(2);
        // s.push(3);
        // // pushAtBtm(s, 5);
        // // String str = "abc";
        // // System.out.println(revStr(str));
        // System.out.println(s);
        // revStack(s);
        // System.out.println(s);
        // int stocks[] = {100, 80, 60, 70, 60, 85, 100};
        // int span[] = new int[stocks.length];
        // stockSpan(stocks, span);
        // for (int i = 0; i < span.length; i++) {
        //     System.out.print(span[i] + " ");
        // }
        // next greast Q
        // int arr[] = {6, 8, 0, 1, 3};
        // int nextGreater[] = new int[arr.length];
        // NxtGreaterEle(arr, nextGreater);
        // for (int i = 0; i < nextGreater.length; i++) {
        //     System.out.print(nextGreater[i] + " ");
        // }
        // String str = "([{}( )])";
        // System.out.println(validParenthesis(str));
        // String str2 = "((a+b)+(c+d))";
        // System.out.println(dublicateParentheses(str2));
        int[] height = {2, 1, 5, 6, 2, 3};

        System.out.println(maxAreaofReactangleStack(height));

    }
}
