class MinStack {
    Stack<Integer> first;
    Stack<Integer> second;

    public MinStack() {
        first = new Stack<>();
        second = new Stack<>();
    }

    public void push(int value) {
        first.push(value);
        if (second.isEmpty() || value <= second.peek()) {
            second.push(value);
        }
    }

    public void pop() {
        if (!first.isEmpty()) {
            int popped = first.pop();
            if (popped == second.peek()) {
                second.pop();
            }
        }
    }

    public int top() {
        return first.peek();
    }

    public int getMin() {
        return second.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */