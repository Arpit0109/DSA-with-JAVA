
public class L4_cnt_unique_subString {

    static class Node {

        Node children[] = new Node[26];
        boolean eow = false;

        public Node() {
            for (int i = 0; i < 26; i++) {
                children[i] = null;

            }
        }

    }
    public static Node root = new Node();
    public static int cnt = 1;

    public static void insert(String word) {
        Node curr = root;

        for (int lvl = 0; lvl < word.length(); lvl++) {

            int idx = word.charAt(lvl) - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
                cnt++;
            }
            curr = curr.children[idx];

        }
        curr.eow = true;
    }

    public static boolean search(String word) {

        Node curr = root;

        for (int i = 0; i < word.length(); i++) {

            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx];

        }

        return curr.eow;

    }

    public static void cnt_unique_String(String str) {
        for (int i = 0; i < str.length(); i++) {
            insert(str.substring(i));
        }

    }
    public static String ans = "";

    public static void LongestWord(Node root, String temp) {

        if (root == null) {
            return;
        }
        for (int i = 0; i < 26; i++) {
            if (root.children[i] != null && root.children[i].eow == true) {
                temp += (char) (i + 'a');
                if (temp.length() > ans.length()) {
                    ans = temp;
                }
                LongestWord(root.children[i], temp);
                temp = temp.substring(0, temp.length() - 1);
            }

        }
    }

    public static void Group_Anagrams_Together(String[] str)
    {
      
    }

    public static void main(String[] args) {

        // cnt_unique_String("apple");
        // System.out.println(cnt);
        String words[] = {"a", "banana", "app", "appl", "ap", "apply", "apple"};

        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }
        LongestWord(root, "");
        System.out.println(ans);

    }
}
