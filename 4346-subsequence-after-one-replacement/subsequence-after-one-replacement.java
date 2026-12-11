class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        int[] pre = new int[n + 1];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == m) {
                for (int k = i + 1; k <= n; k++) {
                    pre[k] = m + 1;
                }
                break;
            }
            j++;
            pre[i + 1] = j;
        }

        int[] suf = new int[n + 1];
        suf[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0) {
                for (int k = i; k >= 0; k--) {
                    suf[k] = -1;
                }
                break;
            }
            suf[i] = j;
            j--;
        }

        if (pre[n] <= m) {
            return true;
        }

        for (int k = 0; k < n; k++) {
            if (pre[k] <= m && suf[k + 1] >= 0 && pre[k] < suf[k + 1]) {
                return true;
            }
        }
        return false;
    }
}