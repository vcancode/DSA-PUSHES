/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    List<Integer> list = new ArrayList<>();
    HashMap<TreeNode,TreeNode> mp = new HashMap<>();
    Set<TreeNode> st = new HashSet<>();
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        if(root==null) return list;

        helper(root,target,k);

        return list;
    }

    public void helper(TreeNode root,TreeNode target,int k){
        if(root==null) return ;

        if(root==target){
            if(k==0) list.add(root.val);
            st.add(root);
            populate(root.left,k,1);
            populate(root.right,k,1);
            populate(mp.get(root),k,1);
        }
        if(root.left!=null){
            mp.put(root.left,root);
            helper(root.left,target,k);
        }
        if(root.right!=null){
            mp.put(root.right,root);
            helper(root.right,target,k);
        }

    }

    public void populate(TreeNode root, int k,int dist){
        if(root==null) return;

        st.add(root);
        if(k==dist) {
            list.add(root.val);
            return ;
        }

        if(!st.contains(root.left)) populate(root.left,k,dist+1);
        if(!st.contains(root.right)) populate(root.right,k,dist+1);
        if(!st.contains(mp.get(root))) populate(mp.get(root),k,dist+1);
    }
}