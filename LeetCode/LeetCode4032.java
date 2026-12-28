import java.util.ArrayList;
import java.util.List;

public class LeetCode4032 {
    @SuppressWarnings("unchecked")
    public int longestSubarray(int[] nums, int k) {
        int n = nums.length;

        int max = 0;
        for (int num : nums) {
            max = Math.max(max, num);
        }

        int[] spf = new int[max + 1];

        for (int i = 0; i <= max; i++) {
            spf[i] = i;
        }

        for (int i = 2; i * i <= max; i++) {
            if (spf[i] == i) {
                for (int j = i * i; j <= max; j += i) {
                    if (spf[j] == j) {
                        spf[j] = i;
                    }
                }
            }
        }

        List<Integer>[] fact = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            fact[i] = new ArrayList<>();

            int x = nums[i];

            while (x > 1) {
                int p = spf[x];

                fact[i].add(p);

                while (x % p == 0) {
                    x /= p;
                }
            }
        }

        int[] freq = new int[max + 1];

        int l = 0;
        int win = 0;
        int res = 0;

        for (int r = 0; r < n; r++) {
            for (int p : fact[r]) {
                if (freq[p] == 0) {
                    win++;
                }
                freq[p]++;
            }

            while (win > k) {
                for (int p : fact[l]) {
                    freq[p]--;

                    if (freq[p] == 0) {
                        win--;
                    }
                }

                l++;
            }

            res = Math.max(res, r - l + 1);
        }

        return res;
    }
}
