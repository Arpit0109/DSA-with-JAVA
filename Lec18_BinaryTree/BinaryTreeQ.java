
import java.util.ArrayList;
import java.util.HashMap;

public class BinaryTreeQ {

    static class Node {

        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

    }

    static boolean isUnivalued(Node root, Node head) {

        if (root == null) {
            return true;
        }

        if (root.data != head.data) {
            return false;
        }

        if (!isUnivalued(root.left, head)) {
            return false;
        }
        if (!isUnivalued(root.right, head)) {
            return false;
        }

        return true;

    }

    static void InvertBtree(Node root) {
        if (root == null) {
            return;
        }

        InvertBtree(root.left);
        InvertBtree(root.right);
        Node temp = root.left;
        root.left = root.right;
        root.right = temp;
    }

    static void preOrder(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    static Node DeleteLeafNode(Node root, int x) {
        if (root == null) {
            return null;
        }

        root.left = DeleteLeafNode(root.left, x);
        root.right = DeleteLeafNode(root.right, x);

        if (root.data == x && root.left == null && root.right == null) {
            return null;
        }
        return root;

    }

    static ArrayList<Node> result = new ArrayList<>();

    static HashMap<String, Integer> map = new HashMap<>();

    static String findDuplicates(Node root) {
        if (root == null) {
            return "#";
        }

        String curr = root.data + "," + findDuplicates(root.left) + "," + findDuplicates(root.right);

        if (map.containsKey(curr)) {
            map.put(curr, map.get(curr) + 1);
        } else {
            map.put(curr, 1);
        }

        if (map.get(curr) == 2) {
            result.add(root);
        }
        return curr;
    }

    static int maxSum(Node root) {
        if (root == null) {
            return 0;
        }

        return Math.max(maxSum(root.left), maxSum(root.right)) + 1;

    }

    public static void main(String[] args) {

        Node root = new Node(-10);

        root.left = new Node(9);
        root.right = new Node(20);

        root.left.left = new Node(15);
        root.left.right = new Node(7);
        // root.right.left = new Node(2);
        // root.right.right = new Node(7);
        // System.out.println(isUnivalued(root, root));
        // InvertBtree(root);
        // preOrder(root);
        // System.out.println();
        // DeleteLeafNode(root, 3);
        // preOrder(root);
        // System.out.println(MaxPathSUm(root));
        // MaxPathSUm(root, 0);;

        System.out.println(maxSum(root));
    }
}
