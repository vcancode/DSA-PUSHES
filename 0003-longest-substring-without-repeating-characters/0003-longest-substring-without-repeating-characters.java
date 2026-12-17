class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character, Integer> mp = new HashMap<>();
       int l=0,r=0,length=0;
        while(r<s.length()){
            char ch = s.charAt(r);
            if(mp.containsKey(ch) && mp.get(ch)>=l ){
                l=mp.get(ch)+1;
                mp.put(ch,r);
                length=Math.max(length,r-l+1);
                r++;
            }
            else{
               mp.put(ch,r);
               length=Math.max(length,r-l+1);
               r++;
            }
        }

        return length;

    }
}