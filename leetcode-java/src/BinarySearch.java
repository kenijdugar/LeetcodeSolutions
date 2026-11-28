// LeetCode 704 - Binary Search (Easy)
// Idea: repeatedly halve the search range of the sorted array.
// Time: O(log n)  Space: O(1)
public class BinarySearch {
    public int search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;   // avoids int overflow
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        BinarySearch sol = new BinarySearch();
        int[] nums = {-1, 0, 3, 5, 9, 12};
        System.out.println(sol.search(nums, 9)); // 4
        System.out.println(sol.search(nums, 2)); // -1
    }
}
