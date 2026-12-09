class Solution {

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> charCount = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            Character letterS = s.charAt(i);
            Character letterT = t.charAt(i);
            charCount.merge(letterS, 1, Integer::sum);
            charCount.merge(letterT, -1, Integer::sum);
        }

        return charCount.values().stream().allMatch(value -> value == 0);
    }

    public boolean isAnagramSorted(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        var sArray = s.toCharArray();
        var tArray = t.toCharArray();

        Arrays.sort(sArray);
        Arrays.sort(tArray);

        return Arrays.equals(sArray, tArray);
    }

}
