class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> orderedNumbers = new TreeSet<>();
        for(int num : nums) {
            orderedNumbers.add(num);
        }
        int longestSequence = 0;
        Integer lastNumber = null;
        int currentSequence = 0;
        for(Integer num : orderedNumbers) {
            if (lastNumber == null || lastNumber + 1 == num) {
                currentSequence++;
            } else {
                currentSequence = 1;
            }
            longestSequence = Math.max(currentSequence, longestSequence);
            lastNumber = num;
        }
        return longestSequence;
    }
}
