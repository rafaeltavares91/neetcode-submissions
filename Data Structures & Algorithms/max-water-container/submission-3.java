class Solution {
    public int maxArea(int[] heights) {
        int maxWater = 0;
        int left = 0;
        int right = heights.length - 1;
        while (left < right) {
            var height = Math.min(heights[left], heights[right]);
            maxWater = Math.max(maxWater, (right - left) * height);

            while (left < right && heights[left] <= height) {
                left++;
            }

            while (left < right && heights[right] <= height) {
                right--;
            }
        }
        return maxWater;
    }
}
