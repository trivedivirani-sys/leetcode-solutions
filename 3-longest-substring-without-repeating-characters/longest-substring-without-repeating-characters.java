
import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> hs = new HashSet<>();

        int count = 0;
        int max = 0;
        int left = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (hs.contains(ch)) {
                while (hs.contains(ch)) {
                    hs.remove(s.charAt(left));
                    left++;
                    count--;
                }
            }

            hs.add(ch);
            count++;

            max = Math.max(max, count);
        }

        return max;
    }
}
