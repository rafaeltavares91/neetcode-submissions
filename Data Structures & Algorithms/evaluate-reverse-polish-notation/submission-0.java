class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String token : tokens) {
            switch (token) {
                case "+" -> stack.push(stack.pop() + stack.pop());
                case "-" -> {
                    var last = stack.pop();
                    var beforeLast = stack.pop();
                    stack.push(beforeLast - last);
                }
                case "*" -> stack.push(stack.pop() * stack.pop());
                case "/" -> {
                    var last = stack.pop();
                    var beforeLast = stack.pop();
                    stack.push(beforeLast / last);
                }
                default -> stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }
}
