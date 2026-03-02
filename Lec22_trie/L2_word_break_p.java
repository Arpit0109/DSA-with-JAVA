
public class L2_word_break_p {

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

    public static void insert(String word) {
        Node curr = root;

        for (int lvl = 0; lvl < word.length(); lvl++) {

            int idx = word.charAt(lvl) - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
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

    public static boolean word_break(String key) {

        if (key.length() == 0) {
            return true;
        }

        for (int i = 1; i <= key.length(); i++) {

            if (search(key.substring(0, i)) && word_break(key.substring(i))) {
                return true;
            }

        }
        return false;
    }

    public static boolean startWithProblem(String key) {
        Node curr = root;
        String str = "";

        for (int i = 0; i < key.length(); i++) {
            int idx = key.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return false;
            }
            // str += key.charAt(i);
            curr = curr.children[idx];

        }

        return true;
    }

    public static void main(String[] args) {
        String words[] = {"i", "like", "samsung", "mobile"};

        for (String word : words) {
            insert(word);
        }

        // String str = "ilikesamsung";
        // System.out.println(word_break(str));
        System.out.println(startWithProblem("sam"));

    }
}
