import java.util.Arrays;

// LeetCode 26 - Remove Duplicates from Sorted Array (Easy)
// Idea: two pointers. 'k' marks where the next unique value goes; 'i' scans the array.
// Time: O(n)  Space: O(1)
public class RemoveDuplicatesFromSortedArray {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int k = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) nums[k++] = nums[i];
        }
        return k;
    }

    public static void main(String[] args) {
        RemoveDuplicatesFromSortedArray sol = new RemoveDuplicatesFromSortedArray();
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int k = sol.removeDuplicates(nums);
        System.out.println(k + " " + Arrays.toString(Arrays.copyOf(nums, k))); // 5 [0, 1, 2, 3, 4]
    }
}
