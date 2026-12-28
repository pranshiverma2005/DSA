
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage using difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = (int) Math.min(n - 1L, (long) i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Calculate coverage at every position
        int[] coverage = new int[n];
        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];
            coverage[i] = active;
        }

        // Step 3: Greedy placement of additional bulbs
        int ans = 0;
        int i = 0;

        while (i < n) {
            if (coverage[i] > 0) {
                i++;
            } else {
                ans++;
                i += 3;
            }
        }

        return ans;
    }
}
