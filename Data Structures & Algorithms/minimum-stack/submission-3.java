class MinStack {
    Stack<Integer> minstack;
    Stack<Integer> stack;

    public MinStack() {
        this.minstack = new Stack<>();
        this.stack = new Stack<>();
    }
    
    public void push(int val) {
        if(minstack.isEmpty() || val <= minstack.peek()){
            minstack.push(val);
        }
        stack.push(val);
    }
    
    public void pop() {
        if(stack.isEmpty()){
            return;
        }
        if(minstack.peek().equals(stack.peek())){
            minstack.pop();
        }
        stack.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minstack.peek();
    }
}
