class Solution {
    public boolean find132pattern(int[] nums) {
        Stack<int[]> st =  new Stack<>(); // rendu vishayalu 1) element , 2) aa element ki next smaller element yedi ???

        int min = Integer.MAX_VALUE;

        for(int x:nums){
            
            while(!st.isEmpty() &&  st.peek()[0]<x) st.pop();

            if(!st.isEmpty()){
                int num = st.peek()[0];
                int  nummin = st.peek()[1];

                if(num>x && nummin<x) return true;
            }

            st.push(new int[]{x,min});

            min=Math.min(x,min);
        }

        return false;
    }
}