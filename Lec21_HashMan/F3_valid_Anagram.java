
import java.util.HashMap;
import java.util.Set;

public class F3_valid_Anagram {

    static boolean valid_Anagram(String s1, String s2) {

        int[] arr1 = new int[26];
        int[] arr2 = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            arr1[s1.charAt(i) - 'a']++;
        }

        for (int i = 0; i < s2.length(); i++) {
            arr2[s2.charAt(i) - 'a']++;
        }
        for (int i = 0; i < arr2.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }

    static boolean valid_Anagram_HashMap(String s1, String s2) {
        HashMap<Character, Integer> map = new HashMap<>();

        if (s1.length() != s2.length()) {
            return false;
        }

        for (int i = 0; i < s1.length(); i++) {
            if (map.containsKey(s1.charAt(i))) {
                map.put(s1.charAt(i), map.get(s1.charAt(i)) + 1);
            } else {
                map.put(s1.charAt(i), 1);

            }
        }
        for (int i = 0; i < s1.length(); i++) {

            if (!map.containsKey(s2.charAt(i))) {
                return false;
            }
            map.put(s2.charAt(i), map.get(s2.charAt(i)) - 1);
        }

        Set<Character> keys = map.keySet();

        for (Character key : keys) {
            if (map.get(key) != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        String s1 = "heart";
        String s2 = "eartha";

        // System.out.println(valid_Anagram(s1, s2));
        System.out.println(valid_Anagram_HashMap(s1, s2));
    }
}
