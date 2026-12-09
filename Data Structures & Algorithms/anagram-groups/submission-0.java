class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> wordAnagrams = new HashMap<>();
        for (String str : strs) {
            var strArray = str.toCharArray();
            Arrays.sort(strArray);
            var sortedStr = new String(strArray);
            if (wordAnagrams.containsKey(sortedStr)) {
                wordAnagrams.get(sortedStr).add(str);
            } else {
                var list = new ArrayList<String>();
                list.add(str);
                wordAnagrams.put(sortedStr, list);
            }
        }
        return new ArrayList<>(wordAnagrams.values());
    }
}
