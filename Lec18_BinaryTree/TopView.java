
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class TopView {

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

    static class Info {

        Node node;
        int hd;

        public Info(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }

    }

    static void TopView(Node root) {
        Queue<Info> q = new LinkedList<>();
        HashMap<Integer, Node> map = new HashMap<>();

        q.add(new Info(root, 0));
        q.add(null);

        int min = 0, max = 0;

        while (!q.isEmpty()) {
            Info curr = q.remove();

            if (curr == null) {
                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                if (!map.containsKey(curr.hd)) {
                    map.put(curr.hd, curr.node);
                }
                if (curr.node.left != null) {
                    q.add(new Info(curr.node.left, curr.hd - 1));
                    min = Math.min(min, curr.hd - 1);
                }

                if (curr.node.right != null) {
                    q.add(new Info(curr.node.right, curr.hd + 1));
                    max = Math.max(max, curr.hd + 1);

                }
            }

        }

        for (int i = min; i <= max; i++) {

            System.out.print(map.get(i).data + " ");

        }
    }

    static void KthLvl(Node root, int k) {
        Queue<Node> q = new LinkedList<>();

        q.add(root);
        q.add(null);
        int cnt = 1;

        while (!q.isEmpty()) {
            Node curr = q.remove();
            if (curr == null) {
                // System.out.println();
                cnt++;

                if (q.isEmpty()) {
                    break;
                }
                q.add(null);
            } else {
                if (cnt == k) {
                    System.out.print(curr.data + " ");
                }
                if (cnt > k) {
                    break;
                }
                if (curr.left != null) {
                    q.add(curr.left);
                }
                if (curr.right != null) {
                    q.add(curr.right);
                }
            }
        }
    }

    static void KthLvlRecur(Node root, int k, int level) {
        if (root == null) {
            return;
        }
        if (level == k) {
            System.out.print(root.data + " ");
        }
        KthLvlRecur(root.left, k, level + 1);
        KthLvlRecur(root.right, k, level + 1);
    }

    static boolean getPath(Node root, int n, ArrayList<Node> al) {

        if (root == null) {
            return false;
        }
        al.add(root);
        if (root.data == n) {
            return true;
        }

        if (getPath(root.left, n, al) || getPath(root.right, n, al)) {
            return true;
        }

        al.removeLast();
        return false;

    }

    static Node lCA(Node root, int n1, int n2) {
        ArrayList<Node> Path1 = new ArrayList<>();
        ArrayList<Node> Path2 = new ArrayList<>();

        getPath(root, n1, Path1);
        getPath(root, n2, Path2);

        int i = 0;

        for (; i < Path1.size() && i < Path2.size(); i++) {
            if (Path1.get(i) != Path2.get(i)) {
                break;
            }

        }

        return Path1.get(i - 1);
    }

    static Node Lca2(Node root, int n1, int n2) {
        if (root == null || root.data == n1 || root.data == n2) {
            return root;
        }

        Node leftLca = Lca2(root.left, n1, n2);
        Node rightLca = Lca2(root.right, n1, n2);

        if (leftLca == null) {
            return rightLca;
        }
        if (rightLca == null) {
            return leftLca;
        }

        return root;
    }

    static int lcaDist(Node root, int n) {
        if (root == null) {
            return -1;
        }

        if (root.data == n) {
            return 0;

        }

        int leftdist = lcaDist(root.left, n);
        int rightdist = lcaDist(root.right, n);

        if (leftdist == -1 && rightdist == -1) {
            return -1;
        } else if (leftdist == -1) {
            return rightdist + 1;
        } else {
            return leftdist + 1;
        }

    }

    static int minDist(Node root, int n1, int n2) {
        Node lca = Lca2(root, n1, n2);
        int dist1 = lcaDist(lca, n1);
        int dist2 = lcaDist(lca, n2);

        return dist1 + dist2;
    }

    static int KthAncester(Node root, int n, int k) {
        if (root == null) {
            return -1;
        }
        if (root.data == n) {
            return 0;
        }

        int leftdist = KthAncester(root.left, n, k);
        int rightdist = KthAncester(root.right, n, k);

        if (leftdist == -1 && rightdist == -1) {
            return -1;
        }
        int max = Math.max(leftdist, rightdist);

        if (max + 1 == k) {
            System.out.println(root.data);
        }

        return max + 1;

    }

    static int sumTree(Node root) {
        if (root == null) {

            return 0;
        }

        int leftSum = sumTree(root.left);
        int rightSum = sumTree(root.right);

        int data = root.data;

        int newLeft = root.left == null ? 0 : root.left.data;
        int newRight = root.right == null ? 0 : root.right.data;

        root.data = newLeft + leftSum + newRight + rightSum;

        return data;

        // int sum = leftSum + rightSum + root.data;
        // root.data = leftSum + rightSum;
        // return sum;
    }

    public static void main(String[] args) {

        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();

        Node newnNode = tree.buildTree(nodes);

        // TopView(newnNode);
        // KthLvl(newnNode, 3);
        // KthLvlRecur(newnNode, 3, 1);
        // System.out.println(lCA(newnNode, 4, 5).data);
        // System.out.println(Lca2(newnNode, 4, 5).data);
        // System.out.println(minDist(newnNode, 4, 6));
        // System.out.println(KthAncester(newnNode, 4, 2));
        System.out.println(sumTree(newnNode));

    }
}
