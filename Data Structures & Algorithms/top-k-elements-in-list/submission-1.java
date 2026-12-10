class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> elementCount = new HashMap<>();
        for (int num : nums) {
            elementCount.merge(num, 1, Integer::sum);
        }

        Queue<Map.Entry<Integer, Integer>> queue = new PriorityQueue<>(Map.Entry.comparingByValue());

        for (var entry : elementCount.entrySet()) {
            queue.offer(entry);
            if (queue.size() > k) {
                queue.poll();
            }
        }

        return queue.stream()
                .mapToInt(Map.Entry::getKey)
                .toArray();
        }
}
