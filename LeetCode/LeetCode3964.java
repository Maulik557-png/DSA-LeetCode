public class LeetCode3964 {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] covered = new boolean[n];
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            covered[i] = active > 0;
        }

        int res = 0;
        int i = 0;

        while (i < n) {
            if (covered[i]) {
                i++;
                continue;
            }

            int j = i;
            while (j < n && !covered[j]) {
                j++;
            }

            int len = j - i;
            res += (len + 2) / 3;
            i = j;
        }

        return res;
    }
}
