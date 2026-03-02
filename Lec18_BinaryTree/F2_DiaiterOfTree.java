
public class F2_DiaiterOfTree {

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
    }

    static int Height(Node root) {
        if (root == null) {
            return 0;
        }
        int lh = Height(root.left);
        int rh = Height(root.right);

        return Math.max(rh, lh) + 1;
    }

    static int Diamiter(Node root) {
        if (root == null) {
            return 0;
        }
        int lDia = Diamiter(root.left);
        int rDia = Diamiter(root.right);

        int lH = Height(root.left);
        int rH = Height(root.right);

        int dia = lH + rH + 1;

        return Math.max(Math.max(lDia, rDia), dia);

    }

    static class Info {

        int diam;
        int ht;

        public Info(int diam, int ht) {
            this.diam = diam;
            this.ht = ht;
        }

    }

    static Info Diameter2(Node root) {

        if (root == null) {
            return new Info(0, 0);
        }

        Info leftInfo = Diameter2(root.left);
        Info rightInfo = Diameter2(root.right);

        int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
        int Height = Math.max(leftInfo.ht, rightInfo.ht) + 1;

        return new Info(diam, Height);

    }

    static boolean isIdentical(Node root, Node subRoot) {
        if (root == null && subRoot == null) {
            return true;
        } else if (root == null || subRoot == null || root.data != subRoot.data) {
            return false;
        }

        if (!isIdentical(root.left, subRoot.left)) {
            return false;
        }
        if (!isIdentical(root.right, subRoot.right)) {
            return false;
        }
        return true;
    }

    static boolean SUbTree(Node head1, Node head2) {

        if (head1 == null) {
            return false;
        }

        if (head1.data == head2.data) {
            if (isIdentical(head1, head2)) {
                return true;
            }

        }
        return SUbTree(head1.left, head2) || SUbTree(head1.right, head2);
    }

    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();

        Node newnNode = tree.buildTree(nodes);

        Node head2 = new Node(2);
        head2.left = new Node(4);
        head2.right = new Node(5);

        // System.out.println(Diameter2(newnNode).diam);
        // System.out.println(Diamiter(newnNode));
        System.out.println(SUbTree(newnNode, head2));

    }
}
