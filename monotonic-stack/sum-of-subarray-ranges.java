
class Solution {
    public long subArrayRanges(int[] nums) {
        long[] ans = {0};
        for (int i = 0; i < nums.length; i++) {
            rec(i, nums, Integer.MAX_VALUE, Integer.MIN_VALUE, ans);
        }
        return ans[0];
    }

    static void rec(int pos, int[] nums, int min, int max, long[] ans) {
        if (pos == nums.length) return;
        min = Math.min(min, nums[pos]);
        max = Math.max(max, nums[pos]);
        ans[0] += (long) max - min;
        rec(pos + 1, nums, min, max, ans);
    }
}
