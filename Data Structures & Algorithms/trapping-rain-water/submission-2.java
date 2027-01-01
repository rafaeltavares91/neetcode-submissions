class Solution {
    public int trap(int[] height) {
        int highestHeightIndex = getHighestHeightIndex(height);
        var totalWaterLeft = getTotalWaterLeft(height, highestHeightIndex);
        var totalWaterRight = getTotalWaterRight(height, highestHeightIndex);

        return totalWaterLeft + totalWaterRight;
    }

    private static int getHighestHeightIndex(int[] height) {
        int highestHeight = 0;
        int highestHeightIndex = 0;
        for (int i = 0; i < height.length; i++) {
            if (highestHeight < height[i]) {
                highestHeightIndex = i;
                highestHeight = height[i];
            }
        }
        return highestHeightIndex;
    }

    private static int getTotalWaterLeft(int[] height, int highestHeightIndex) {
        var totalWaterLeft = 0;
        var leftColumnHeight = 0;
        for (int i = 0; i < highestHeightIndex; i++) {
            var currentBarHeight = height[i];
            if (leftColumnHeight == 0 && currentBarHeight == 0) { // procurando left
                continue;
            }
            if (leftColumnHeight == 0 && currentBarHeight > 0) { // achou left
                leftColumnHeight = currentBarHeight;
                continue;
            }
            if (leftColumnHeight > 0 && currentBarHeight > leftColumnHeight) { // atualizou left
                leftColumnHeight = currentBarHeight;
                continue;
            }
            if (leftColumnHeight > 0 && currentBarHeight < leftColumnHeight) {
                totalWaterLeft = totalWaterLeft + (leftColumnHeight - currentBarHeight);
            }
        }
        return totalWaterLeft;
    }

    private static int getTotalWaterRight(int[] height, int highestHeightIndex) {
        var totalWaterRight = 0;
        var rightColumnHeight = 0;
        for (int j = height.length-1; j > highestHeightIndex; j--) {
            var currentBarHeight = height[j];
            if (rightColumnHeight == 0 && currentBarHeight == 0) { // procurando right
                continue;
            }
            if (rightColumnHeight == 0 && currentBarHeight > 0) { // achou right
                rightColumnHeight = currentBarHeight;
                continue;
            }
            if (rightColumnHeight > 0 && currentBarHeight > rightColumnHeight) { // atualizou right
                rightColumnHeight = currentBarHeight;
                continue;
            }
            if (rightColumnHeight > 0 && currentBarHeight < rightColumnHeight) {
                totalWaterRight = totalWaterRight + (rightColumnHeight - currentBarHeight);
            }
        }
        return totalWaterRight;
    }

}
