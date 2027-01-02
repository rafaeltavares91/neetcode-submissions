class Solution {
    public int lengthOfLongestSubstring(String s) {
        int longestSubstring = 0;
        int left = 0;
        Set<Character> uniqueChars = new HashSet<>();
        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);
            while (uniqueChars.contains(currentChar)) {
                uniqueChars.remove(s.charAt(left));
                left++;
            }
            uniqueChars.add(currentChar);
            longestSubstring = Math.max(longestSubstring, uniqueChars.size());
        }
        return longestSubstring;
    }
}
