// LeetCode 556 - Next Greater Element III (Medium)
// Idea: "next permutation" of the digits.
//  1) find the rightmost digit that is smaller than its right neighbour (pivot)
//  2) swap it with the smallest digit to its right that is bigger than it
//  3) reverse everything after the pivot position
// Time: O(d)  Space: O(d), d = number of digits
public class NextGreaterElementIII {
    public int nextGreaterElement(int n) {
        char[] d = String.valueOf(n).toCharArray();
        int i = d.length - 2;
        while (i >= 0 && d[i] >= d[i + 1]) i--;
        if (i < 0) return -1;                    // digits already in descending order

        int j = d.length - 1;
        while (d[j] <= d[i]) j--;
        swap(d, i, j);
        reverse(d, i + 1, d.length - 1);

        long result = Long.parseLong(new String(d));
        return result > Integer.MAX_VALUE ? -1 : (int) result;
    }

    private void swap(char[] a, int i, int j) { char t = a[i]; a[i] = a[j]; a[j] = t; }

    private void reverse(char[] a, int l, int r) {
        while (l < r) swap(a, l++, r--);
    }

    public static void main(String[] args) {
        NextGreaterElementIII sol = new NextGreaterElementIII();
        System.out.println(sol.nextGreaterElement(12));          // 21
        System.out.println(sol.nextGreaterElement(21));          // -1
        System.out.println(sol.nextGreaterElement(2147483476));  // -1 (overflow)
    }
}
