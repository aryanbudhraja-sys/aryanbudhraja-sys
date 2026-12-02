import java.util.ArrayList;
import java.util.List;

public class TreeTraversalNext {


    static class Node {
        int x;
        Node left, right, parent;
        Node(int x) { this.x = x; }
    }

    static Node link(Node parent, Node left, Node right) {
        parent.left = left;
        parent.right = right;
        if (left != null) left.parent = parent;
        if (right != null) right.parent = parent;
        return parent;
    }

    static Node preorderNext(Node x) {
        if (x.left != null) return x.left;
        if (x.right != null) return x.right;
        Node y = x;
        while (y.parent != null && (y == y.parent.right || y.parent.right == null)) {
            y = y.parent;
        }
        if (y.parent == null) return null;
        return y.parent.right;
    }

    static Node inorderNext(Node x) {
        if (x.right != null) {
            Node y = x.right;
            while (y.left != null) y = y.left;
            return y;
        }
        Node y = x;
        while (y.parent != null && y == y.parent.right) {
            y = y.parent;
        }
        return y.parent;
    }

    static Node postorderNext(Node x) {
        if (x.parent == null) return null;
        Node p = x.parent;
        if (x == p.right || p.right == null) return p;
        Node y = p.right;
        while (y.left != null || y.right != null) {
            y = (y.left != null) ? y.left : y.right;
        }
        return y;
    }

    static Node firstPreorder(Node root) { return root; }

    static Node firstInorder(Node root) {
        Node y = root;
        while (y.left != null) y = y.left;
        return y;
    }

    static Node firstPostorder(Node root) {
        Node y = root;
        while (y.left != null || y.right != null) {
            y = (y.left != null) ? y.left : y.right;
        }
        return y;
    }

    public static void main(String[] args) {
        //        1
        //      /   \
        //     2     3
        //    / \     \
        //   4   5     6
        //      /
        //     7
        Node n1 = new Node(1), n2 = new Node(2), n3 = new Node(3), n4 = new Node(4);
        Node n5 = new Node(5), n6 = new Node(6), n7 = new Node(7);
        link(n1, n2, n3);
        link(n2, n4, n5);
        link(n3, null, n6);
        link(n5, n7, null);

        List<Integer> pre = new ArrayList<>();
        for (Node cur = firstPreorder(n1); cur != null; cur = preorderNext(cur)) pre.add(cur.x);

        List<Integer> in = new ArrayList<>();
        for (Node cur = firstInorder(n1); cur != null; cur = inorderNext(cur)) in.add(cur.x);

        List<Integer> post = new ArrayList<>();
        for (Node cur = firstPostorder(n1); cur != null; cur = postorderNext(cur)) post.add(cur.x);

        System.out.println("Preorder  (expected [1, 2, 4, 5, 7, 3, 6]): " + pre);
        System.out.println("Inorder   (expected [4, 2, 7, 5, 1, 3, 6]): " + in);
        System.out.println("Postorder (expected [4, 7, 5, 2, 6, 3, 1]): " + post);
    }
}
