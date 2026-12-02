public class BinaryTree {

    static class BTNode {
        int x;
        BTNode left, right;
        BTNode(int x) { this.x = x; }
    }

    BTNode root;

    BinaryTree(BTNode root) {
        this.root = root;
    }
}
