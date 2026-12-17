class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] d = new int[n];
        for (int i = 1; i < n; i++) {
            d[i] = nums[i] - nums[i - 1];
        }

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 2);
        Arrays.fill(right, 2);

        left[0] = 1;
        right[n - 1] = 1;

        for (int i = 2; i < n; i++) {
            if (d[i] == d[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        for (int i = n - 3; i >= 0; i--) {
            if (d[i + 1] == d[i + 2]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = Math.max(left[n - 2], right[1]) + 1;

        for (int i = 1; i < n - 1; i++) {
            int diff = nums[i + 1] - nums[i - 1];

            int best = Math.max(left[i - 1], right[i + 1]) + 1;

            if (diff % 2 == 0) {
                diff /= 2;

                int l = 1;
                int r = 1;

                if (i > 1 && d[i - 1] == diff) {
                    l = left[i - 1];
                }

                if (i + 2 < n && d[i + 2] == diff) {
                    r = right[i + 1];
                }

                best = Math.max(best, l + r + 1);
            }

            ans = Math.max(ans, best);
        }

        return ans;
    }
}