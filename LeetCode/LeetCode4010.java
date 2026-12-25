import java.util.Arrays;

public class LeetCode4010 {
    public long maxPairStrength(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        long s = 0;

        for (int i = 0; i < n - 1; i++) {
            long a = (long) nums[i];
            for (int r = i + 1; r < n; r++) {
                long b = (long) nums[r];
                long gcd = gcd(a, b);
                long str = a * b / (gcd * gcd);
                if (str > s) {
                    s = str;
                }
            }
        }
        return s;
    }

    public long gcd(long a, long b) {

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
