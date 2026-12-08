public class Dec8P2256 {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        int res = 0;
        long total = 0;
        long left = 0;
        long best = Long.MAX_VALUE;
        for (int x : nums) {
            total += x;
        }
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long diff = Math.abs(left / (i + 1) - (total - left) / Math.max(n - i - 1, 1));
            if (diff < best) {
                best = diff;
                res = i;
            }
        }

        return res;
    }
}
