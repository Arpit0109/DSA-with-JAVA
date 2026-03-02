
public class L3_Prifix {

    static class Node {

        Node children[] = new Node[26];
        boolean eow = false;
        int frequecy;

        public Node() {
            for (int i = 0; i < 26; i++) {
                children[i] = null;

            }
            frequecy = 1;
        }

    }
    public static Node root = new Node();

    public static void insert(String word) {
        Node curr = root;
        for (int lvl = 0; lvl < word.length(); lvl++) {

            int idx = word.charAt(lvl) - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            } else {
                curr.children[idx].frequecy++;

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

        return curr.eow == true;

    }

    public static void prifix(Node root, String ans) {

        if (root == null) {
            return;
        }
        if (root.frequecy == 1) {
            System.out.println(ans);
            return;
        }
        for (int i = 0; i < root.children.length; i++) {

            if (root.children[i] != null) {
                prifix(root.children[i], ans + (char) (i + 'a'));
            }

        }
    }

    public static void prifix_itration(String key) {

        Node curr = root;
        String str = "";

        for (int i = 0; i < key.length(); i++) {
            int idx = key.charAt(i) - 'a';

            if (curr.children[idx] == null) {
                return;
            }

            str += key.charAt(i);
            curr = curr.children[idx];
            if (curr.frequecy == 1) {
                break;
            }

        }
        System.out.println(str);

    }

    public static void main(String[] args) {

        String arr[] = {"zebra", "dog", "duck", "dove"};

        for (String word : arr) {
            insert(word);
        }

        root.frequecy = -1;
        // prifix(root, "");

        for (int i = 0; i < arr.length; i++) {
            prifix_itration(arr[i]);

        }

    }
}
