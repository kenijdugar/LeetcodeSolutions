import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// LeetCode 1 - Two Sum (Easy)
// Idea: store each number's index in a HashMap; for each x check if (target - x) was already seen.
// Time: O(n)  Space: O(n)
public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) return new int[]{seen.get(need), i};
            seen.put(nums[i], i);
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        TwoSum sol = new TwoSum();
        System.out.println(Arrays.toString(sol.twoSum(new int[]{2, 7, 11, 15}, 9))); // [0, 1]
        System.out.println(Arrays.toString(sol.twoSum(new int[]{3, 2, 4}, 6)));      // [1, 2]
    }
}
