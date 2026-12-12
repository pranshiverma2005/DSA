
class Solution {
    public long maxProduct(int[] nums) {

        int first = 0;
        int second = 0;

        for (int num : nums) {

            int val = Math.abs(num);

            if (val >= first) {
                second = first;
                first = val;
            }
            else if (val > second) {
                second = val;
            }
        }

        return (long) first * second * 100000;
    }
}
