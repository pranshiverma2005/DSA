
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] s = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            s[i] = s[i - 1] + nums[i - 1];
            c[i] = c[i - 1] + cost[i - 1];
        }

        long[] dp = new long[n + 1];

        long INF = Long.MAX_VALUE / 4;
        java.util.Arrays.fill(dp, INF);

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {

                long current = dp[j]
                        + s[i] * (c[i] - c[j])
                        + (long) k * c[n];

                if (j > 0) {
                    current -= (long) k * c[j];
                }

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n];
    }
}
