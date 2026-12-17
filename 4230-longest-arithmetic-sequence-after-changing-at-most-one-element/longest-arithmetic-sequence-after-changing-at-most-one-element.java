class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] f = new int[n];
        int[] g = new int[n];

        f[0] = 1;
        f[1] = 2;
        for (int i = 2; i < n; i++) {
            f[i] = (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) ? f[i - 1] + 1 : 2;
        }

        g[n - 1] = 1;
        g[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            g[i] = (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) ? g[i + 1] + 1 : 2;
        }

        int ans = 3;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, f[i]);
            if (i > 0) ans = Math.max(ans, f[i - 1] + 1);
            if (i < n - 1) ans = Math.max(ans, g[i + 1] + 1);

            if (i > 0 && i < n - 1) {
                int diff = nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    int d = diff / 2;
                    int len = 3;
                    if (i >= 2 && nums[i - 1] - nums[i - 2] == d) len += f[i - 1] - 1;
                    if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) len += g[i + 1] - 1;
                    ans = Math.max(ans, len);
                }
            }
        }
        return ans;
    }
}