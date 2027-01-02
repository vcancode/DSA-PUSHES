class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int second = -1;

        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                int num = c-'0';
                if(largest<num){
                    second=largest;
                    largest  = c-'0';
                }
                else if(num>second &&  num !=largest) second = num;
            }
        }


        return second;
    }
}