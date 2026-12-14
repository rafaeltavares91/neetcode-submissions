class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> uniqueNumbers = new HashSet<>();
        for(int num : nums) {
            uniqueNumbers.add(num);
        }
        int longestSequence = 0;
        for(Integer num : uniqueNumbers) {
            if (uniqueNumbers.contains(num+1)) {
                continue;
            }
            int currentSequence = 1;
            int previousNumber = num-1;
            while (uniqueNumbers.contains(previousNumber)) {
                currentSequence++;
                previousNumber--;
            }
            longestSequence = Math.max(currentSequence, longestSequence);
        }
        return longestSequence;
    }
}
