class Solution {
    public int furthestDistanceFromOrigin(String moves) {
        int leftCount = 0;
        int rightCount = 0;

        for (char c : moves.toCharArray()) {
            if (c == 'L') {
                leftCount++;
            }

            if (c == 'R') {
                rightCount++;
            }
        }

        if (leftCount >= rightCount) {
            leftCount = moves.length() - rightCount;
            return leftCount - rightCount;
        }

        rightCount = moves.length() - leftCount;
        return rightCount - leftCount;
    }
}