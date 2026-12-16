import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Longest Substring Without Repeating Characters
 * Pattern: Sliding Window (Variable Size + HashMap)
 * Time Complexity: O(n) — each character is visited at most twice by left and right pointers
 * Space Complexity: O(min(n, m)) — map stores at most m unique characters in the charset
 */
public class LongestSubstringWithoutRepeating {

    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeenIndex = new HashMap<>();
        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);

            // Move left forward only so the active window stays free of duplicates
            if (lastSeenIndex.containsKey(current)) {
                left = Math.max(left, lastSeenIndex.get(current) + 1);
            }

            lastSeenIndex.put(current, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        LongestSubstringWithoutRepeating solver = new LongestSubstringWithoutRepeating();
        System.out.println(solver.lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(solver.lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(solver.lengthOfLongestSubstring("pwwkew"));   // 3
    }
}