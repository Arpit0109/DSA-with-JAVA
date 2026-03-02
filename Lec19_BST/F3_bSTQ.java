
import java.util.ArrayList;

public class F3_bSTQ {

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

    static int sum;

    static void rangeSumofBST(Node root, int l, int r) {
        if (root == null) {
            return;
        }

        if (root.data >= l && root.data <= r) {
            rangeSumofBST(root.left, l, r);
            rangeSumofBST(root.right, l, r);
        } else if (root.data < l) {
            rangeSumofBST(root.right, l, r);

        } else {
            rangeSumofBST(root.left, l, r);

        }
        if (root.data >= l && root.data <= r) {
            sum += root.data;
        }
    }
    static int min = Integer.MAX_VALUE;
    static Node closestNode = null;

    static Node closestEleInBST(Node root, int k) {
        if (root == null) {
            return null;
        }
        int diff = Math.min(min, Math.abs(k - root.data));

        if (diff < min) {
            min = diff;
            closestNode = root;
        }

        if (k <= root.data) {
            return closestEleInBST(root.left, k);
        } else {
            return closestEleInBST(root.right, k);

        }

    }

    static int count = 0;
    static int answer = -1;

    static void KthsmEle(Node root, int k) {

        if (root == null) {
            return;
        }

        KthsmEle(root.left, k);

        count++;
        if (count == k) {
            answer = root.data;
            return;
        }

        KthsmEle(root.right, k);
    }

    static void revInOrder(Node root, ArrayList<Integer> arr) {
        if (root == null) {
            return;
        }
        revInOrder(root.right, arr);
        arr.add(root.data);
        revInOrder(root.left, arr);
    }

    static Node buildTree(ArrayList<Integer> arr, int s, int e) {

        if (s > e) {
            return null;
        }
        int mid = (s + e) / 2;
        Node newNode = new Node(arr.get(mid));

        newNode.right = buildTree(arr, s, mid - 1);
        newNode.left = buildTree(arr, mid + 1, e);

        return newNode;
    }

    static Node TwoSumBSTs(Node root) {

        ArrayList<Integer> arr = new ArrayList<>();

        revInOrder(root, arr);
        System.out.println(arr);

        for (int i = 1; i < arr.size(); i++) {

            arr.set(i, arr.get(i) + arr.get(i - 1));

        }

        System.out.println(arr);

        return buildTree(arr, 0, arr.size() - 1);
    }

    static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(5);
        root.left = new Node(3);
        root.right = new Node(8);
        root.left.left = new Node(2);
        root.left.right = new Node(4);
        root.right.right = new Node(10);

        // rangeSumofBST(root, 5, 11);
        // System.out.println(sum);
        // closestEleInBST(root, 19);
        // System.out.println(min);
        // System.out.println(closestNode.data);
        // System.out.println(KthsmEle(root, 2));
        // KthsmEle(root, 3);
        // System.out.println(answer);
        Node newNOde = TwoSumBSTs(root);

        // System.out.println(newNOde.data);
        inorder(newNOde);
    }
}
