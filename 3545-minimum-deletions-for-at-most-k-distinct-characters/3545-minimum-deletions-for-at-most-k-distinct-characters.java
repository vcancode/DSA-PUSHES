class Solution {
    public int minDeletion(String s, int k) {
        int[] counts = new int[26];
        int sum=0;
        for (char c : s.toCharArray())
            counts[c - 'a']++;

        Arrays.sort(counts);
        for(int i=0;i<=26-k-1;i++){
            sum+=counts[i];
        }

        return sum;
    }
}