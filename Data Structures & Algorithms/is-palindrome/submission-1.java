class Solution {
    public boolean isPalindrome(String s) {
        int beginIndex = 0;
        int endIndex = s.length()-1;
        String sLower = s.toLowerCase();
        while (beginIndex < endIndex) {
            char beginChar = sLower.charAt(beginIndex);
            char endChar = sLower.charAt(endIndex);

            if (!Character.isLetterOrDigit(beginChar)) {
                beginIndex++;
                continue;
            } 
            if (!Character.isLetterOrDigit(endChar)) {
                endIndex--;
                continue;
            }
            if (beginChar != endChar) {
                return false;
            }
            beginIndex++;
            endIndex--;
        }
        return true;
    }
}
