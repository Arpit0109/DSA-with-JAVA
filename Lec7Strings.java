
import java.util.Arrays;

public class Lec7Strings {

    public static void palindrone(String str) {
        String str2 = new String();

        // for (int i = str.length() - 1; i >= 0; i--) {
        //     str2 += str.charAt(i);
        // }
        // System.out.println(str + " " + str2);
        // if (str.equals(str2)) {
        //     System.out.println("palodrown");
        // } else {
        //     System.out.println("not");
        // }
        boolean s = false;
        for (int i = 0; i < str.length() / 2; i++) {
            if (str.charAt(i) == str.charAt(str.length() - 1 - i)) {
                s = true;
                System.out.println(s);
            } else {
                {
                    s = false;
                }
            }

        }
        System.out.println(s);
    }

    public static void shortestpath(String str) {
        int x = 0, y = 0;

        for (int i = 0; i < str.length(); i++) {
            char dri = str.charAt(i);
            if (dri == 'W') {
                x--;
            } else if (dri == 'E') {
                x++;
            } else if (dri == 'N') {
                y++;
            } else {
                y--;
            }

        }
        System.out.println("shortst path is " + Math.sqrt(x * x + y * y));

    }

    public static void convertUpperCase(String str) {
        String arr[] = str.split(" ");
        StringBuilder sb = new StringBuilder("");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i].toUpperCase().charAt(0) + arr[i].substring(1, arr[i].length()) + " ");

            sb.append(arr[i].toUpperCase().charAt(0) + arr[i].substring(1, arr[i].length()) + " ");

        }

        System.out.println(sb);

    }

    public static void Compression(String str) {
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            Integer cnt = 1;

            while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {
                cnt++;
                i++;
            }
            sb.append(str.charAt(i));
            if (cnt > 1) {
                sb.append(cnt);
            }

        }
        System.out.println(sb);

    }

    public static void CntLowercase(String str) {
        int cnt = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 'a' && str.charAt(i) <= 'z') {
                cnt++;
            }

        }
        System.out.println(cnt);
    }

    public static void anagrams(String str1, String str2) {

        str1.toLowerCase();
        str2.toLowerCase();
        char arr[] = str1.toCharArray();
        char arr2[] = str2.toCharArray();

        Arrays.sort(arr);
        Arrays.sort(arr2);

        boolean result = Arrays.equals(arr, arr2);

        if (result) {
            System.out.println("isAnagrams");

        } else {
            System.out.println("isAnagrams not");

        }

    }

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        String str = "NS";

        // System.out.println(str);
        // palindrone(str);
        // shortestpath(str);
        // StringBuilder sb = new StringBuilder("");
        // for (char i = 'a'; i <= 'z'; i++) {
        //     sb.append(i);
        // }
        // System.out.println(sb.length());
        // String str2 = "hi i am arpit";
        // convertUpperCase(str2);
        // String str3 = "aaabbbbccc";
        // Compression(str3);
        // CntLowercase(str3);
        String str4 = "car";
        String str5 = "acr";

        anagrams(str4, str5);
    }
}
