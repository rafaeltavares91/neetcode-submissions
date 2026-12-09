class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> wordAnagrams = new HashMap<>();
        for (String str : strs) {
            var strArray = str.toCharArray();
            Arrays.sort(strArray);
            var sortedStr = new String(strArray);
            wordAnagrams.computeIfAbsent(sortedStr, key -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(wordAnagrams.values());
    }
}
