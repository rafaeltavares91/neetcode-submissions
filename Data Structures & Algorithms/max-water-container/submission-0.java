class Solution {
    public int maxArea(int[] heights) {
        int maxWater = 0;
        
        int left = 0;
        int right = heights.length - 1;
        while (left < right) {
            var width = right - left;
            maxWater = Math.max(maxWater, width * Math.min(heights[left], heights[right]));
            if (heights[left] < heights[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxWater;
    }
}
