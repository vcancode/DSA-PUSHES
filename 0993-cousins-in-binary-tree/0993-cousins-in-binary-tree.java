/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isCousins(TreeNode root, int x, int y) {
        int levelx = level(root,x);
        TreeNode parentx = parent(root,x);

        int levely=level(root,y);
        TreeNode parenty=parent(root,y);

        return (levelx==levely && parentx!=parenty);
    }
    public int level(TreeNode root, int target) {
    if (root == null) {
        return -1;
    }

    if (root.val == target) {
        return 0;
    }

    int left = level(root.left, target);
    if (left != -1) {
        return left + 1;
    }

    int right = level(root.right, target);
    if (right != -1) {
        return right + 1;
    }

    return -1;
}

public TreeNode parent(TreeNode root, int target) {
    if (root == null) {
        return null;
    }

    if (root.left != null && root.left.val == target) {
        return root;
    }

    if (root.right != null && root.right.val == target) {
        return root;
    }

    TreeNode left = parent(root.left, target);
    TreeNode right = parent(root.right,target);

    if(left!=null) return left;
    else if(right!=null) return right;

    return null;
}

}