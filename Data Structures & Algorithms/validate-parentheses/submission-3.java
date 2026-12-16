class Solution {

    private Map<Character, Character> parentesesMatch = new HashMap<>();

    public Solution() {
        parentesesMatch.put(']','[');
        parentesesMatch.put(')','(');
        parentesesMatch.put('}','{');
    }

    public boolean isValid(String s) {
        if (s.length() % 2 != 0) {
            return false;
        }
        Set<Character> keySet = parentesesMatch.keySet();
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char currChar = s.charAt(i);
            if (keySet.contains(currChar)) {
                if (stack.isEmpty() || stack.pop() != parentesesMatch.get(currChar)) {
                    return false;
                }
            } else {
                stack.push(currChar);
            }
        }
        return stack.isEmpty();
    }
}
