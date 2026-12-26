class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        List<Integer> result = new ArrayList<>();

        for (int num : bulbs) {
            freq[num]++;
        }

        for (int i = 1; i <= 100; i++) {
            if (freq[i] % 2 != 0) {
                result.add(i);
            }
        }

        return result;
    }
}