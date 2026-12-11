
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        int j = 0;
        left[0] = 0;

        // Earliest possible positions for prefix
        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) {
                left[i + 1] = m + 1;
            } else {
                left[i + 1] = j + 1;
                j++;
            }
        }

        j = m - 1;
        right[n] = m - 1;

        // Latest possible positions for suffix
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) {
                right[i] = -1;
            } else {
                right[i] = j - 1;
                j--;
            }
        }

        // Check if one character can be replaced
        for (int i = 0; i < n; i++) {
            if (left[i] <= right[i + 1]) {
                return true;
            }
        }

        // Check if no replacement is needed
        return left[n] <= m;
    }
}
