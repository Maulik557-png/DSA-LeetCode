import java.util.HashMap;
import java.util.Map;

public class LeetCode4008 {
    public long minInitialStrength(int[] m, int[][] b) {
        Map<Integer, Long> map = new HashMap<>();
        int n = m.length;
        long debt = 0L;
        long hp = 0L;
        long bonus = 0L;

        for (int[] a : b) {
            int l = a[0];
            int r = a[1];
            long power = a[2];

            map.put(l, map.getOrDefault(l, 0L) + power);
            map.put(r + 1, map.getOrDefault(r + 1, 0L) - power);
        }

        for (int i = 0; i < n; i++) {
            bonus += map.getOrDefault(i, 0L);

            long need = m[i] - bonus;

            if (need > 0) {
                hp = Math.max(hp, debt + need);
            }

            debt += m[i];
        }

        return hp;
    }
}
