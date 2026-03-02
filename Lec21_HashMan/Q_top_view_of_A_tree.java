
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

public class Q_top_view_of_A_tree {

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

    static class Info {

        int val;
        Node node;

        public Info(int val, Node node) {
            this.val = val;
            this.node = node;
        }

    }

    static void Top_View(Node root) {
        Queue<Info> q = new LinkedList<>();
        HashMap<Integer, Node> map = new HashMap<>();

        q.add(new Info(0, root));

        while (!q.isEmpty()) {
            Info curr = q.remove();

            if (!map.containsKey(curr.val)) {
                map.put(curr.val, curr.node);
            }
            if (curr.node.left != null) {
                q.add(new Info(curr.val - 1, curr.node.left));

            }

            if (curr.node.right != null) {
                q.add(new Info(curr.val + 1, curr.node.right));

            }
        }

        for (Integer each : map.keySet()) {
            System.out.print(map.get(each).data + " ");
        }

    }

    public static void main(String[] args) {
        Node root = new Node(20);

        root.left = new Node(8);
        root.right = new Node(22);

        root.left.left = new Node(5);
        root.left.right = new Node(3);
        root.left.left.left = new Node(10);

        Top_View(root);
    }
}
