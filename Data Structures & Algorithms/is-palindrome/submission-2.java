class Solution {
    public boolean isPalindrome(String s) {
        int leftIndex = 0;
        int rightIndex = s.length()-1;
        while (leftIndex < rightIndex) {
            char leftChar = s.charAt(leftIndex);
            char rightChar = s.charAt(rightIndex);
            if (!Character.isLetterOrDigit(leftChar)) {
                leftIndex++;
                continue;
            } 
            if (!Character.isLetterOrDigit(rightChar)) {
                rightIndex--;
                continue;
            }
            if (Character.toLowerCase(leftChar) != Character.toLowerCase(rightChar)) {
                return false;
            }
            leftIndex++;
            rightIndex--;
        }
        return true;
    }
}
