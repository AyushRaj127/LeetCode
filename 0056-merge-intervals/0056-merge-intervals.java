class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < intervals.length;) {
            int start = intervals[i][0];
            int end = intervals[i][1];

            while (i < intervals.length && intervals[i][0] <= end) {
                end = Math.max(end, intervals[i][1]);
                i++;
            }

            result.add(new int[]{start, end});
        }

        return result.toArray(new int[0][]);
    }
}