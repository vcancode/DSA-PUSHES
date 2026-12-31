class Solution {
    int index;

    public TreeNode buildTree(int[] inorder, int[] postorder) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        index = postorder.length - 1;

        return helper(postorder, 0, inorder.length - 1, map);
    }

    private TreeNode helper(int[] postorder, int start, int end,
                            HashMap<Integer, Integer> map) {

        if (start > end) return null;

        int rootVal = postorder[index--];

        TreeNode node = new TreeNode(rootVal);

        int inorderIndex = map.get(rootVal);

        // Right first!
        node.right = helper(postorder, inorderIndex + 1, end, map);

        // Then left
        node.left = helper(postorder, start, inorderIndex - 1, map);

        return node;
    }
}