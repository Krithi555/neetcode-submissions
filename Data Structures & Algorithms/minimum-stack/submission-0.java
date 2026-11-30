class MinStack {

    public MinStack() {
        
    }
    Stack<Integer> stack = new Stack<>();
    public void push(int val) {
        stack.push(val);
    }
    
    public void pop() {

        if(!stack.isEmpty()){
            stack.pop();
        }
        
    }
    
    public int top() {
        if(!stack.isEmpty()){
            return stack.peek();
        }
       return -1; 
    }
    
    public int getMin() {
        Stack<Integer> stack1 = new Stack<>();
        int val=0;
        if(!stack.isEmpty()){
           val = stack.pop();
        }
		
        int curr=0;
        stack1.push(val);
         while(!stack.isEmpty()){
             curr=stack.pop();
             if(val>curr){
               val=curr;   
                }
   
             stack1.push(curr);
   
             }
             while(!stack1.isEmpty()){
			 
			     int x = stack1.pop();
				 stack.push(x);
			 
			 }

        return val;
    }
}
