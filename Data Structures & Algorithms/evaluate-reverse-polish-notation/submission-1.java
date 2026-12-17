class Solution {
    private static final Map<String, IntBinaryOperator> OPERATORS = Map.of(
            "+", (a, b) -> a + b,
            "-", (a, b) -> a - b,
            "*", (a, b) -> a * b,
            "/", (a, b) -> a / b
    );

    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : tokens) {
            var operator = OPERATORS.get(token);
            if (operator != null) {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(operator.applyAsInt(a, b));
            } else {
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }
}
