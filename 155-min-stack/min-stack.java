class MinStack {
    private final Deque <Integer> stack = new ArrayDeque<>();
    private final Deque <Integer> minStack = new ArrayDeque<>();

    public MinStack() {
        
    }
    
    public void push(int value) {
        stack.push(value);
        if(minStack.isEmpty() || value <= minStack.peek()){
            minStack.push(value);
        }
    }
    
    public void pop() {
        int removed = stack.pop();
        if(!minStack.isEmpty() && removed == minStack.peek()){
            minStack.pop();
        }
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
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