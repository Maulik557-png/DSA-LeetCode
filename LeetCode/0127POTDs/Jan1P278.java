/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Jan1P278 {
    public int firstBadVersion(int n) {
        int l = 1;
        int r = n;
        int mid = (l + r) / 2;
        while (l < r) {
            mid = l + (r - l) / 2;
            if (!isBadVersion(mid)) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }
}
