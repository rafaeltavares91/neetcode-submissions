class Solution {
    public int lengthOfLongestSubstring(String s) {
        int longestSubstring = 0;
        for (int i = 0; i < s.length(); i++) {
            Set<Character> uniqueChars = new HashSet<>();
            for (int j = i; j < s.length(); j++) {
                if (uniqueChars.contains(s.charAt(j))) {
                    break;
                } else {
                    uniqueChars.add(s.charAt(j));
                    longestSubstring = Math.max(longestSubstring, uniqueChars.size());
                }
            }
        }
        return longestSubstring;
    }
}
