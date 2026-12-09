class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numberPosition = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            var currentNumber = nums[i];
            var missingNumber = target - currentNumber;
            if (numberPosition.containsKey(missingNumber)) {
                return new int[] {numberPosition.get(missingNumber), i};
            }
            numberPosition.put(currentNumber, i);
        }
        throw new IllegalArgumentException("Every input must have a match.");
    }
}
