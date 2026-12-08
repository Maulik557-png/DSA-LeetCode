public class LeetCode3561 {
    private boolean diff(char a, char b) {
        int d = Math.abs(a - b);
        return d == 1 || d == 25;
    }

    public String resultingString(String s) {
        StringBuilder res = new StringBuilder();
        for (char ch : s.toCharArray()) {
            int len = res.length();
            if (len > 0 && diff(res.charAt(len - 1), ch)) {
                res.setLength(len - 1);
            } else {
                res.append(ch);
            }
        }

        return res.toString();
    }
}
