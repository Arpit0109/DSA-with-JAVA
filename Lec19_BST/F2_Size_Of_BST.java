
import java.util.ArrayList;

public class F2_Size_Of_BST {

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

    static class info {

        boolean isBST;
        int size;
        int min;
        int max;

        public info(boolean isBST, int size, int min, int max) {
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }

    }

    static int MaxBST = 0;

    static info largestBST(Node root) {

        if (root == null) {
            return new info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }

        info left = largestBST(root.left);
        info right = largestBST(root.right);

        int size = left.size + right.size + 1;
        int min = Math.min(root.data, Math.min(left.min, right.min));
        int max = Math.max(root.data, Math.max(left.max, right.max));

        if (left.max >= root.data || right.min <= root.data) {
            return new info(false, size, min, max);
        }

        if (left.isBST && right.isBST) {
            MaxBST = Math.max(MaxBST, size);
            return new info(true, size, min, max);
        }
        return new info(false, size, min, max);

    }

    static void allNode(Node root, ArrayList<Integer> al) {
        if (root == null) {
            return;
        }

        allNode(root.left, al);
        al.add(root.data);
        allNode(root.right, al);
    }

    static Node sortedArrToBST(ArrayList<Integer> arr, int s, int e) {
        if (s > e) {
            return null;
        }

        int mid = (s + e) / 2;

        Node newNode = new Node(arr.get(mid));
        newNode.left = sortedArrToBST(arr, s, mid - 1);
        newNode.right = sortedArrToBST(arr, mid + 1, e);

        return newNode;
    }

    static Node mergeBST(Node root1, Node root2) {
        ArrayList<Integer> al = new ArrayList<>();
        allNode(root1, al);

        ArrayList<Integer> al2 = new ArrayList<>();
        allNode(root2, al2);

        ArrayList<Integer> al3 = new ArrayList<>();
        int i = 0, j = 0;
        while (i < al.size() && j < al2.size()) {
            if (al.get(i) < al2.get(j)) {
                al3.add(al.get(i));
                i++;
            } else {
                al3.add(al2.get(j));
                j++;
            }
        }
        while (i < al.size()) {
            al3.add(al.get(i));
            i++;
        }
        while (j < al2.size()) {
            al3.add(al2.get(j));
            j++;
        }

        Node newNode = sortedArrToBST(al3, 0, al3.size() - 1);

        return newNode;

    }

    static void inOrder(Node root) {
        if (root == null) {
            return;
        }

        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public static void main(String[] args) {

        Node root1 = new Node(2);
        root1.left = new Node(1);
        root1.right = new Node(4);

        Node root2 = new Node(9);
        root2.left = new Node(3);
        root2.right = new Node(12);

        Node root = mergeBST(root1, root2);

        inOrder(root);

    }
}
