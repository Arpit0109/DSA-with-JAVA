
import java.util.LinkedList;
import java.util.Queue;

public class F1_BuildTree {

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

    static class BinaryTree {

        int idx = -1;

        Node buildTree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }

            Node newnNode = new Node(nodes[idx]);
            newnNode.left = buildTree(nodes);
            newnNode.right = buildTree(nodes);

            return newnNode;
        }

        void preOrder(Node root) {
            if (root == null) {
                return;
            }
            System.out.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);

        }

        void inOrder(Node root) {
            if (root == null) {
                return;
            }
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);

        }

        void postOrder(Node root) {
            if (root == null) {
                return;
            }
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + " ");

        }

        void levelOrder(Node root) {

            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);
            while (!q.isEmpty()) {
                Node temp = q.remove();
                if (temp == null) {
                    System.out.println();
                    if (q.isEmpty()) {
                        break;
                    } else {
                        q.add(null);
                    }
                } else {
                    System.out.print(temp.data + " ");
                    if (temp.left != null) {
                        q.add(temp.left);

                    }
                    if (temp.right != null) {
                        q.add(temp.right);
                    }
                }

            }

        }

        int Height(Node root) {
            if (root == null) {
                return 0;
            }

            int lh = Height(root.left);
            int rh = Height(root.right);

            int max = Math.max(rh, lh) + 1;

            return max;
        }

        int cntOfNode(Node root) {
            if (root == null) {
                return 0;
            }

            int lh = cntOfNode(root.left);
            int rh = cntOfNode(root.right);

            int max = lh + rh + 1;

            return max;
        }

        int sumOfNOde(Node root) {
            if (root == null) {
                return 0;
            }

            int lh = sumOfNOde(root.left);
            int rh = sumOfNOde(root.right);

            int max = lh + rh + root.data;

            return max;
        }
    }

    public static void main(String[] args) {

        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();

        Node newnNode = tree.buildTree(nodes);

        // System.out.println(newnNode.data);
        // tree.preOrder(newnNode);
        // tree.levelOrder(newnNode);
        // System.out.println(tree.Height(newnNode));
        // System.out.println(tree.cntOfNode(newnNode));
        System.out.println(tree.sumOfNOde(newnNode));
    }

}
