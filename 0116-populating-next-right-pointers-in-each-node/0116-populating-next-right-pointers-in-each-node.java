class Solution {
    public Node connect(Node root) {
        

        if (root == null) {
            return root;
        }

        Deque<Node> queue = new ArrayDeque<>();
        queue.offer(root);
        
        

        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            

            for (int i = 0; i < levelSize; i++) {
                Node curr = queue.poll();

                if(i==levelSize-1) curr.next=null;

                else curr.next = queue.peek();

                if (curr.left != null) {
                    queue.offer(curr.left);
                }

                if (curr.right != null) {
                    queue.offer(curr.right);
                }
            }

            
        }

        

        return root;
    }
}