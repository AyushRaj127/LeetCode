class Solution {
    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    public int maxVowels(String s, int k) {
        int count = 0;
        int max = 0;

        for (int right = 0; right < k; right++) {
            if (isVowel(s.charAt(right))) {
                count++;
            }
        }

        max = count;

        for (int right = k; right < s.length(); right++) {
            if (isVowel(s.charAt(right - k))) {
                count--;
            }

            if (isVowel(s.charAt(right))) {
                count++;
            }

            max = Math.max(max, count);
        }

        return max;
    }
}