import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class LeetCode4049 {
    public int countSpecialIntegers(int[] nums) {
        int n = nums.length;
        Map<Integer, List<Integer>> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            int num = nums[i];
            if (map.containsKey(num)) {
                map.get(num).add(i);
            } else {
                map.put(num, new ArrayList<>());
                map.get(num).add(i);
            }
        }

        for (int i = 0; i < n; i++) {
            int num = nums[i];
            if (map.get(num).size() >= 3) {
                set.add(num);
            }
        }

        int res = 0;

        for (int i : set) {
            List<Integer> list = map.get(i);
            Collections.sort(list);

            int interval = list.get(1) - list.get(0);
            boolean failed = false;
            for (int j = 1; j < list.size() - 1; j++) {
                int curr = list.get(j + 1) - list.get(j);

                if (interval != curr) {
                    failed = true;
                    break;
                }
            }
            if (!failed) {
                res++;
            }
        }

        return res;
    }
}
