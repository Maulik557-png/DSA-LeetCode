public class Dec19P1961 {
    public static boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = words[i].length();
        }

        String[] st = new String[n];
        int c = 0;
        for (int i = 0; i < n; i++) {
            StringBuilder sb = new StringBuilder();

            int l = arr[i];

            if (c + l > s.length()) {
                return false;
            }

            for (int j = 0; j < l; j++) {
                sb.append(s.charAt(j + c));
            }

            c += l;
            st[i] = sb.toString();
        }

        for (int i = 0; i < n; i++) {
            if (!st[i].equals(words[i])) {
                return false;
            }
        }

        return c == s.length();
    }

    public static void main(String[] args) {
        String s = "iloveleetcode";
        String[] words = new String[] { "i", "love", "leetcode", "apples" };

        System.out.println(isPrefixString(s, words));
    }
}
