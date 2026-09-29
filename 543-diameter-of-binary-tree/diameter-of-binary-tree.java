class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}
    TreeNode (int val) {this.val = val; }

    TreeNode(int val , TreeNode left , TreeNode right ) {
        this.val = val;
        this.right = right;
        this.left = left;
    }
}

class Solution {
    private int diameter = 0;

    public int diameterOfBinaryTree (TreeNode root){
    height(root);
    return diameter;
}
private int height ( TreeNode node){
if ( node == null) return 0;

int leftHeight = height(node.right);
int rightHeight = height(node.left);

diameter = Math.max (diameter , leftHeight + rightHeight );

return 1 + Math.max(leftHeight , rightHeight);
}
}
