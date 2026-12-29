class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length -1;

        while (left < right) {
            var leftNumber = numbers[left];
            var rightNumber = numbers[right];
            var twoSum = leftNumber + rightNumber;

            if (twoSum == target) {
                return new int[]{left+1, right+1};
            } else if (twoSum < target) {
                left++;
            } else {
                right--;
            } 
        }
        throw new IllegalArgumentException();
    }
}
