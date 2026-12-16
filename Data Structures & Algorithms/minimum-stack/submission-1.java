class MinStack {

    private final List<Integer> stack;
    private int min;

    public MinStack() {
        stack = new ArrayList<>();
        min = Integer.MAX_VALUE;
    }

    public void push(int val) {
        stack.add(val);
        if (val < min) {
            min = val;
        }
    }

    public void pop() {
        var last = top();
        stack.removeLast();
        if (min == last) {
            min = stack.stream().min(Integer::compareTo).orElse(Integer.MAX_VALUE);
        }
    }

    public int top() {
        return stack.getLast();
    }

    public int getMin() {
        return min;
    }

}
