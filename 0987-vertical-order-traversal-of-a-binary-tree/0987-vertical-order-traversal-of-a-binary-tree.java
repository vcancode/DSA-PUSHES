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

 //## dfs variant -> check submission again for bfs variant
class Solution {
    List<int[]> list  = new ArrayList<>();

    public void dfs(TreeNode root,int row,int col){
        if(root==null)return;

        int[] arr = {col,row,root.val};

        list.add(arr);

        dfs(root.left,row+1,col-1);
        dfs(root.right,row+1,col+1);

    }
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        if(root==null) return new ArrayList<>();

        dfs(root,0,0);

        Collections.sort(list,(a,b)->{
            if(a[0]!=b[0]) return a[0]-b[0];

            if(a[1]!=b[1]) return a[1]-b[1];

            return  a[2]-b[2];
        });

        int previdx = Integer.MIN_VALUE;
        List<List<Integer>> ans  =  new ArrayList<>();

        for(int[]  node :  list){

            if(previdx!=node[0]){
                ans.add(new ArrayList<>());
                previdx=node[0];
            }

            ans.get(ans.size()-1).add(node[2]);
        }

        return ans;
    }
}