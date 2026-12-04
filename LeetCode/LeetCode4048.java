import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LeetCode4048 {
    public int countSpecialIntegers(int[] nums) {
        int n = nums.length;
        int[] freq = new int[101];
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i : nums) {
            freq[i]++;
        }

        for (int i = 0; i < n; i++) {
            int num = nums[i];
            if (map.containsKey(num)) {
                map.get(num).add(i);
            } else {
                map.put(num, new ArrayList<>());
                map.get(num).add(i);
            }
        }

        int res = 0;

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] == 3) {
                List<Integer> list = map.get(i);
                Collections.sort(list);
                if (list.get(1) - list.get(0) == list.get(2) - list.get(1)) {
                    res++;
                }
            }
        }

        return res;
    }
}
