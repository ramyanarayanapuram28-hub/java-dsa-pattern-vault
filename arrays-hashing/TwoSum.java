import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Two Sum
 * Pattern: Arrays & Hashing (Complement Lookup)
 * Time Complexity: O(n) — single pass with O(1) average HashMap lookup
 * Space Complexity: O(n) — stores up to n elements in the map
 */
public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seenIndex = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seenIndex.containsKey(complement)) {
                return new int[]{seenIndex.get(complement), i};
            }
            seenIndex.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        TwoSum solver = new TwoSum();
        System.out.println(Arrays.toString(solver.twoSum(new int[]{2, 7, 11, 15}, 9))); // [0, 1]
        System.out.println(Arrays.toString(solver.twoSum(new int[]{3, 2, 4}, 6)));       // [1, 2]
    }
}