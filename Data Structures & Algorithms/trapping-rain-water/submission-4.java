class Solution {
    public int trap(int[] height) {
        int highestHeightIndex = getHighestHeightIndex(height);
        
        var totalWaterLeft = getTotalWaterLeft(height, highestHeightIndex);
        var totalWaterRight = getTotalWaterRight(height, highestHeightIndex);

        return totalWaterLeft + totalWaterRight;
    }

    private int getHighestHeightIndex(int[] height) {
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

    private int getTotalWaterLeft(int[] height, int highestHeightIndex) {
        var totalWaterLeft = 0;
        var leftColumnHeight = 0;
        for (int i = 0; i < highestHeightIndex; i++) {
            var currentBarHeight = height[i];
            leftColumnHeight = Math.max(leftColumnHeight, currentBarHeight);
            totalWaterLeft += leftColumnHeight - currentBarHeight;
        }
        return totalWaterLeft;
    }

    private int getTotalWaterRight(int[] height, int highestHeightIndex) {
        var totalWaterRight = 0;
        var rightColumnHeight = 0;
        for (int j = height.length-1; j > highestHeightIndex; j--) {
            var currentBarHeight = height[j];
            rightColumnHeight = Math.max(rightColumnHeight, currentBarHeight);
            totalWaterRight += rightColumnHeight - currentBarHeight;
        }
        return totalWaterRight;
    }

}
