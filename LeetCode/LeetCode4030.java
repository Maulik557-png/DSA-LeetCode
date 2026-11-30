public class LeetCode4030 {
    public boolean isPalindromic(String s) {
        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {
            sb.append(String.format("%8s", Integer.toBinaryString(ch)).replace(' ', '0'));
        }

        int l = 0;
        int r = sb.length() - 1;

        String str = sb.toString();

        while (l < r) {
            if (str.charAt(l) != str.charAt(r)) {
                return false;
            }

            l++;
            r--;
        }

        return true;
    }
}
