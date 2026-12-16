class Solution {
    public boolean checkIfPangram(String sentence) {
        int[] seen = new int[26];

        for (char c : sentence.toCharArray()) {
            seen[c - 'a']++;
        }

        for (int num : seen) {
            if (num == 0) return false;
        }

        return true;
    }
}