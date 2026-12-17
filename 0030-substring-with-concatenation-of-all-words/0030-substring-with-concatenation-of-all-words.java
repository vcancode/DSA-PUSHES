import java.util.*;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> ans = new ArrayList<>();

        int n = s.length();
        int k = words.length;
        int len = words[0].length();
        int totalLen = k * len;

        if (n < totalLen) return ans;

        Map<String, Integer> wordCount = new HashMap<>();

        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        for (int i = 0; i < len; i++) {
            int left = i;
            int count = 0;

            Map<String, Integer> window = new HashMap<>();

            for (int right = i; right + len <= n; right += len) {
                String word = s.substring(right, right + len);

                if (!wordCount.containsKey(word)) {
                    window.clear();
                    count = 0;
                    left = right + len;
                    continue;
                }

                window.put(word, window.getOrDefault(word, 0) + 1);
                count++;

                while (window.get(word) > wordCount.get(word)) {
                    String leftWord = s.substring(left, left + len);

                    window.put(leftWord, window.get(leftWord) - 1);
                    count--;
                    left += len;
                }

                if (count == k) {
                    ans.add(left);

                    String leftWord = s.substring(left, left + len);
                    window.put(leftWord, window.get(leftWord) - 1);
                    count--;
                    left += len;
                }
            }
        }

        return ans;
    }
}