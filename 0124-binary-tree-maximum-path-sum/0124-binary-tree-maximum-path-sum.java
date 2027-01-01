class Solution {
    int sum=Integer.MIN_VALUE;
    public int helper(TreeNode root){
        if(root==null) return 0;

        int left = helper(root.left);
        int right = helper(root.right);

        int currval = root.val;

        int maxtoreturn = Math.max(currval+right+left,Math.max(currval+right,currval+left));

        int finalmax = Math.max(maxtoreturn,currval);

        sum = Math.max(sum,finalmax);

        return Math.max(currval,currval+Math.max(left,right));

    }
    public int maxPathSum(TreeNode root) {
        helper(root);
        return sum;
    }
}