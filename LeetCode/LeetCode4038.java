public class LeetCode4038 {
    public int countSpecialIntegers(int[] nums) {
        int n = nums.length;
        int[] freq = new int[101];

        for (int i = 0; i < n; i++) {
            if (i == 0 || nums[i] != nums[i - 1]) {
                freq[nums[i]]++;
            }
        }

        int res = 0;

        for (int i : freq) {
            if (i == 1) {
                res++;
            }
        }

        return res;
    }

    public static void main(String[] args) {
        System.out.println(new LeetCode4038().countSpecialIntegers(new int[] { 37, 71 }));
    }
}
