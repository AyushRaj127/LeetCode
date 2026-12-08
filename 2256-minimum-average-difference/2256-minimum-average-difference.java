class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        long prefix = 0;
        long min = Integer.MAX_VALUE;
        int idx = 0;

        for (int i = 0; i < n; i++) {
            total += nums[i];
        }

        for (int i = 0; i < n; i++) {
            long val;
            prefix += nums[i];

            if (i == nums.length - 1) {
                val = prefix / (i + 1);
            } else {
                val = Math.abs(prefix / (i + 1) - (total - prefix) / (n - 1 - i));
            }

            if (min > val) {
                min = val;
                idx = i;
            }       
        }

        return idx;
    }
}