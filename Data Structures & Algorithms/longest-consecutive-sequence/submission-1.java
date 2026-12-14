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
            if (lastNumber == null) {
                lastNumber = num;
                currentSequence++;
            } else {
                if (lastNumber + 1 == num) {
                    currentSequence++;
                    lastNumber = num;
                } else {
                    currentSequence = 1;
                    lastNumber = num;
                }
            }
            if (currentSequence > longestSequence) {
                longestSequence = currentSequence;
            }
        }
        return longestSequence;
    }
}
