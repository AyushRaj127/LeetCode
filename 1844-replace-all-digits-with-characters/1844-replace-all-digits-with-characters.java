class Solution {
    public String replaceDigits(String s) {
        for (int i = 1; i < s.length(); i += 2) {
            char[] arr = s.toCharArray();
            arr[i] = (char) (arr[i - 1] + arr[i] - '0');
            s = new String(arr);
        }

        return s;
    }
}