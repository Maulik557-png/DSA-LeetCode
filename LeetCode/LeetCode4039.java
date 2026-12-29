public class LeetCode4039 {
    static long MOD = 1_000_000_007;

    public static int sumDecoded(long[] nums) {
        long res = 0L;
        for (long n : nums) {
            int w = (int) (n % 10);
            long d = n / 10;

            int len = 0;
            long temp = d;

            while (temp > 0) {
                len++;
                temp /= 10;
            }

            int c = 0;
            temp = d;
            StringBuilder sb1 = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            while (temp > 0) {
                int dig = (int) (temp % 10);
                if (c < len - w) {
                    sb2.append(dig);
                } else {
                    sb1.append(dig);
                }

                temp /= 10;
                c++;
            }

            long x = Long.parseLong(sb1.reverse().toString());
            long y = Long.parseLong(sb2.reverse().toString());

            res = (res + modPow(x, y)) % MOD;
        }

        return (int) (res % MOD);
    }

    public static long modPow(long x, long y) {
        long result = 1;

        x %= MOD;

        while (y > 0) {
            if ((y & 1) == 1) {
                result = (result * x) % MOD;
            }

            x = (x * x) % MOD;
            y >>= 1;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(sumDecoded(new long[] { 2522, 2101 }));
    }
}
