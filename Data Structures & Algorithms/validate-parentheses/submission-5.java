class Solution {

    private static final Map<Character, Character> PARENTHESES_MATCH = Map.of(
        ']', '[',
        ')', '(',
        '}', '{'
    );

    public boolean isValid(String s) {
        if (s.length() % 2 != 0) {
            return false;
        }
        Set<Character> keySet = PARENTHESES_MATCH.keySet();
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char currChar = s.charAt(i);
            Character expected = PARENTHESES_MATCH.get(currChar);
            if (expected != null) {
                if (stack.isEmpty() || stack.pop().charValue() != expected.charValue()) {
                    return false;
                }
            } else {
                stack.push(currChar);
            }
        }
        return stack.isEmpty();
    }
}
