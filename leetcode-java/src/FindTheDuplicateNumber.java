// LeetCode 287 - Find the Duplicate Number (Medium)
// Constraint: n+1 numbers in range [1, n], don't modify the array, O(1) extra space.
// Idea: treat nums[i] as a "next pointer". A duplicate means two indices point to the same
// place, so the sequence forms a cycle; the cycle's entrance is the duplicate (Floyd's algorithm).
// Time: O(n)  Space: O(1)
public class FindTheDuplicateNumber {
    public int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];
        do {                                  // phase 1: find a meeting point inside the cycle
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        slow = nums[0];                       // phase 2: find the cycle entrance
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }

    public static void main(String[] args) {
        FindTheDuplicateNumber sol = new FindTheDuplicateNumber();
        System.out.println(sol.findDuplicate(new int[]{1, 3, 4, 2, 2})); // 2
        System.out.println(sol.findDuplicate(new int[]{3, 1, 3, 4, 2})); // 3
    }
}
