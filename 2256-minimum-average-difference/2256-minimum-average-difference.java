class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        long[] prefix = new long[n];
        long min = Integer.MAX_VALUE;
        int idx = 0;

        for (int i = 0; i < n; i++) {
            total += nums[i];

            if (i == 0) {
                prefix[i] = nums[i];
                continue;
            }

            prefix[i] = prefix[i - 1] + nums[i];
        }

        for (int i = 0; i < n; i++) {
            long val;

            if (i == nums.length - 1) {
                val = prefix[i] / (i + 1);
            } else {
                val = Math.abs(prefix[i] / (i + 1) - (total - prefix[i]) / (n - 1 - i));
            }

            if (min > val) {
                min = val;
                idx = i;
            }
        }

        return idx;
    }
}