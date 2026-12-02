import java.util.HashMap;
import java.util.Map;

public class NumberedBinaryTree extends BinaryTree {

    static class NumberedNode extends BTNode {
        int preNum = -1, inNum = -1, postNum = -1;
        NumberedNode(int x) { super(x); }
    }

    static NumberedNode node(int x, NumberedNode left, NumberedNode right) {
        NumberedNode n = new NumberedNode(x);
        n.left = left;
        n.right = right;
        return n;
    }

    NumberedBinaryTree(BTNode root) {
        super(root);
    }

    void preOrderNumbers() {
        preOrderNumbersHelper(root, new int[]{0});
    }

    private void preOrderNumbersHelper(BTNode u, int[] counter) {
        if (u == null) return;
        ((NumberedNode) u).preNum = counter[0]++;
        preOrderNumbersHelper(u.left, counter);
        preOrderNumbersHelper(u.right, counter);
    }

    void inOrderNumbers() {
        inOrderNumbersHelper(root, new int[]{0});
    }

    private void inOrderNumbersHelper(BTNode u, int[] counter) {
        if (u == null) return;
        inOrderNumbersHelper(u.left, counter);
        ((NumberedNode) u).inNum = counter[0]++;
        inOrderNumbersHelper(u.right, counter);
    }

    void postOrderNumbers() {
        postOrderNumbersHelper(root, new int[]{0});
    }

    private void postOrderNumbersHelper(BTNode u, int[] counter) {
        if (u == null) return;
        postOrderNumbersHelper(u.left, counter);
        postOrderNumbersHelper(u.right, counter);
        ((NumberedNode) u).postNum = counter[0]++;
    }

    void collect(BTNode u, Map<Integer, NumberedNode> byValue) {
        if (u == null) return;
        byValue.put(u.x, (NumberedNode) u);
        collect(u.left, byValue);
        collect(u.right, byValue);
    }

    public static void main(String[] args) {
        //        1
        //      /   \
        //     2     3
        //    / \     \
        //   4   5     6
        //      /
        //     7
        NumberedNode root = node(1,
                node(2, node(4, null, null), node(5, node(7, null, null), null)),
                node(3, null, node(6, null, null)));

        NumberedBinaryTree t = new NumberedBinaryTree(root);
        t.preOrderNumbers();
        t.inOrderNumbers();
        t.postOrderNumbers();

        Map<Integer, NumberedNode> byValue = new HashMap<>();
        t.collect(root, byValue);

        int[] order = {1, 2, 3, 4, 5, 6, 7};
        System.out.println("value : preNum  inNum  postNum");
        for (int v : order) {
            NumberedNode n = byValue.get(v);
            System.out.printf("  %d   :   %d      %d      %d%n", v, n.preNum, n.inNum, n.postNum);
        }
    }
}
