class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);

        long result = 0;
        long appeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';

            appeal += i - last[ch];
            result += appeal;

            last[ch] = i;
        }

        return result;
    }
}