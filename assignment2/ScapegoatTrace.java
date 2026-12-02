// Supplementary verification program for Question 3 (not itself a submitted
// "program" for marks -- used to mechanically confirm the hand-traced example
// of inserting 1, 5, 2, 4, 3 into an empty ScapegoatTree).
public class ScapegoatTrace {

    static class Node {
        int x;
        Node left, right, parent;
        Node(int x) { this.x = x; }
    }

    static Node root;
    static int n = 0;
    static double q = 0; // max size seen since the tree was last entirely rebuilt

    static int size(Node u) {
        if (u == null) return 0;
        return 1 + size(u.left) + size(u.right);
    }

    static int depth(Node u) {
        int d = 0;
        while (u.parent != null) { u = u.parent; d++; }
        return d;
    }

    static Node bstInsert(int x) {
        Node u = new Node(x);
        if (root == null) { root = u; return u; }
        Node cur = root;
        while (true) {
            if (x < cur.x) {
                if (cur.left == null) { cur.left = u; u.parent = cur; return u; }
                cur = cur.left;
            } else {
                if (cur.right == null) { cur.right = u; u.parent = cur; return u; }
                cur = cur.right;
            }
        }
    }

    // flatten subtree into sorted array (in-order), then rebuild as a balanced BST
    static void flatten(Node u, java.util.List<Integer> out) {
        if (u == null) return;
        flatten(u.left, out);
        out.add(u.x);
        flatten(u.right, out);
    }

    static Node buildBalanced(java.util.List<Integer> a, int lo, int hi) {
        if (lo > hi) return null;
        int mid = lo + (hi - lo + 1) / 2;
        Node m = new Node(a.get(mid));
        m.left = buildBalanced(a, lo, mid - 1);
        if (m.left != null) m.left.parent = m;
        m.right = buildBalanced(a, mid + 1, hi);
        if (m.right != null) m.right.parent = m;
        return m;
    }

    static void rebuild(Node w) {
        java.util.List<Integer> values = new java.util.ArrayList<>();
        flatten(w, values);
        Node parent = w.parent;
        Node replacement = buildBalanced(values, 0, values.size() - 1);
        replacement.parent = parent;
        if (parent == null) {
            root = replacement;
        } else if (parent.left == w) {
            parent.left = replacement;
        } else {
            parent.right = replacement;
        }
    }

    static void printTree(Node u, String prefix, boolean isRoot) {
        if (u == null) return;
        System.out.println(prefix + (isRoot ? "root " : "") + u.x + " (size=" + size(u) + ", depth=" + depth(u) + ")");
        if (u.left != null) printTree(u.left, prefix + "  L-", false);
        if (u.right != null) printTree(u.right, prefix + "  R-", false);
    }

    static void add(int x) {
        Node u = bstInsert(x);
        n++;
        q = Math.max(q, n);
        int d = depth(u);
        double bound = Math.log(q) / Math.log(1.5);
        System.out.printf("%ninsert %d -> depth=%d, q=%.0f, log_1.5(q)=%.4f%n", x, d, q, bound);
        if (d > bound) {
            System.out.println("  depth bound exceeded -> searching for scapegoat");
            Node w = u;
            while (w.parent != null && 3 * size(w) <= 2 * size(w.parent)) {
                w = w.parent;
            }
            Node scapegoat = w.parent;
            System.out.println("  scapegoat = " + scapegoat.x + " (subtree size=" + size(scapegoat) + ")");
            rebuild(scapegoat);
            System.out.println("  rebuilt subtree rooted at " + scapegoat.x);
        }
        System.out.println("  tree after this insertion:");
        printTree(root, "  ", true);
    }

    public static void main(String[] args) {
        int[] seq = {1, 5, 2, 4, 3};
        for (int x : seq) add(x);
    }
}
