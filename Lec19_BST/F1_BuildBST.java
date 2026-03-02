
import java.util.ArrayList;

public class F1_BuildBST {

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

    static Node sortedArrToBST(int[] arr, int s, int e) {
        if (s > e) {
            return null;
        }
        int mid = (s + e) / 2;
        Node newNode = new Node(arr[mid]);

        newNode.left = sortedArrToBST(arr, s, mid - 1);
        newNode.right = sortedArrToBST(arr, mid + 1, e);

        return newNode;
    }

    static void mirrorBST(Node root) {
        if (root == null) {
            return;
        }

        mirrorBST(root.left);
        mirrorBST(root.right);

        Node temp = root.right;
        root.right = root.left;
        root.left = temp;

    }

    static boolean validBST(Node root, Node min, Node max) {
        if (root == null) {
            return true;
        }

        if (min != null && root.data <= min.data) {
            return false;
        } else if (max != null && root.data >= max.data) {
            return false;
        }

        return validBST(root.left, min, root) && validBST(root.right, root, max);

    }

    static void rootToPath(Node root, ArrayList<Integer> al) {
        if (root == null) {

            return;
        }
        al.add(root.data);
        if (root.left == null && root.right == null) {
            System.out.println(al);
        }
        rootToPath(root.left, al);
        rootToPath(root.right, al);
        al.removeLast();

    }

    static void printRange(Node root, int k1, int k2) {
        if (root == null) {
            return;
        }
        if (k1 <= root.data && k2 >= root.data) {
            printRange(root.left, k1, k2);
            System.out.print(root.data + " ");
            printRange(root.right, k1, k2);

        } else if (k1 < root.data) {
            printRange(root.left, k1, k2);
        } else {
            printRange(root.right, k1, k2);

        }
    }

    static Node delete(Node root, int val) {
        if (root.data > val) {
            root.left = delete(root.left, val);
        } else if (root.data < val) {
            root.right = delete(root.right, val);
        } else {
            if (root.left == null && root.right == null) {
                return null;
            } else if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {
                Node IS = FindInorderSuccessor(root.right);
                root.data = IS.data;
                root.right = delete(root.right, IS.data);
            }
        }
        return root;
    }

    static Node FindInorderSuccessor(Node root) {
        while (root.left != null) {
            root = root.left;
        }

        return root;
    }

    static boolean SearchBST(Node root, int val) {
        if (root == null) {
            return false;
        }
        if (root.data == val) {
            return true;
        }

        if (val < root.data) {
            return SearchBST(root.left, val);
        } else {
            return SearchBST(root.right, val);
        }

    }

    static Node buildTree(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }

        if (root.data > val) {
            root.left = buildTree(root.left, val);
        } else {
            root.right = buildTree(root.right, val);

        }

        return root;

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

        // int[] nodes = {5, 1, 3, 4, 2, 7};
        // Node root = null;
        // for (int i = 0; i < nodes.length; i++) {
        //     root = buildTree(root, nodes[i]);
        // }
        // // inOrder(root);
        // System.out.println(SearchBST(root, 1));
        int[] values = {8, 5, 3, 1, 4, 6, 10, 11, 14};

        Node root = null;
        for (int i = 0; i < values.length; i++) {
            root = buildTree(root, values[i]);
        }
        // inOrder(root);
        // inOrder(root);
        // System.out.println();
        // delete(root, 6);
        // inOrder(root);

        // printRange(root, 5, 12);
        // ArrayList<Integer> al = new ArrayList<>();
        // rootToPath(root, al);
        // System.out.println(validBST(root, null, null));
        inOrder(root);
        System.out.println();
        mirrorBST(root);
        inOrder(root);

    }
}
