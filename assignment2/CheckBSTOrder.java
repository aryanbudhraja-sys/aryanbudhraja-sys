public class CheckBSTOrder {

    static class Node {
        int x;
        Node left, right;
        Node(int x) { this.x = x; }
    }

    static Node node(int x, Node left, Node right) {
        Node n = new Node(x);
        n.left = left;
        n.right = right;
        return n;
    }

    static boolean isBST(Node r) {
        return isBSTHelper(r, null, null);
    }

    static boolean isBSTHelper(Node r, Integer min, Integer max) {
        if (r == null) return true;
        if (min != null && r.x <= min) return false;
        if (max != null && r.x >= max) return false;
        return isBSTHelper(r.left, min, r.x) && isBSTHelper(r.right, r.x, max);
    }

    public static void main(String[] args) {
        // Valid BST:
        //        5
        //      /   \
        //     3     8
        //    / \   / \
        //   1   4 7   9
        Node valid = node(5,
                node(3, node(1, null, null), node(4, null, null)),
                node(8, node(7, null, null), node(9, null, null)));

        // Invalid: 6 is in 5's left subtree but 6 > 5 (violates order at the root)
        //        5
        //      /   \
        //     3     8
        //    / \
        //   1   6
        Node invalidGlobal = node(5,
                node(3, node(1, null, null), node(6, null, null)),
                node(8, null, null));

        // Invalid, but every parent/child pair alone looks fine (5<10, 15>10, 6<15, 20>15):
        // 6 sits in 10's RIGHT subtree yet 6 < 10, which only a global bounds check catches.
        //        10
        //       /   \
        //      5     15
        //           /    \
        //          6      20
        Node invalidLocalOnly = node(10,
                node(5, null, null),
                node(15, node(6, null, null), node(20, null, null)));

        System.out.println("valid tree is a BST (expected true): " + isBST(valid));
        System.out.println("invalidGlobal is a BST (expected false): " + isBST(invalidGlobal));
        System.out.println("invalidLocalOnly is a BST (expected false): " + isBST(invalidLocalOnly));
        System.out.println("empty tree is a BST (expected true): " + isBST(null));
    }
}
