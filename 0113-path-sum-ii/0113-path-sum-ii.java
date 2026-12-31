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
    List<List<Integer>> outerList = new ArrayList<>();

    void solve(TreeNode root, List<Integer> list, int target){
        if(root == null) return;
        list.add(root.val);
        target -= root.val;

        if(root.left == null && root.right == null){
            if(target == 0){
                List<Integer> newList = new ArrayList<>();
                for(int num:list) newList.add(num);
                outerList.add(newList);
                list.remove(list.size() - 1);
                return;
            }
        }

        if(root.left != null) solve(root.left, list, target);
        if(root.right != null) solve(root.right, list, target);

        list.remove(list.size() - 1);
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<Integer> list = new ArrayList<>();
        solve(root, list, targetSum);
        return outerList;
    }
}