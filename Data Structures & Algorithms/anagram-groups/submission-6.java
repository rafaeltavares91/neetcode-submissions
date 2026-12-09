class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> wordAnagrams = new HashMap<>();
        for (String str : strs) {
            var frequencyKey = getFrequencyKey(str);
            wordAnagrams.computeIfAbsent(frequencyKey, key -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(wordAnagrams.values());
    }

    private String getFrequencyKey(String str) {
        int[] charFrequency = new int[26];
        for (int i = 0; i < str.length(); i++) {
            charFrequency[str.charAt(i) - 'a']++;
        }
        return Arrays.toString(charFrequency);
    }
}
