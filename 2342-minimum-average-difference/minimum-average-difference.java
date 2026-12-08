class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length, ans = 0;
        long total = 0, left = 0, best = Long.MAX_VALUE;
        for (int x : nums)
            total += x;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long diff = Math.abs(left / (i + 1) - (total - left) / Math.max(n - i - 1, 1));  // nothing on the right: 0 / 1 = 0
            if (diff < best) {
                best = diff;
                ans = i;
            }
        }
        return ans;
    }
}