class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> stack = new Stack<>();
        for(String token : tokens){

    switch(token){
	    case "+":{
		    if(!stack.isEmpty()){
			
			
			    int val1=stack.pop();
				int val2=stack.pop();
				int val3=val1+val2;
				stack.push(val3);
			
			}
		        break;
		}
		case "-":{
		    if(!stack.isEmpty()){
			
			
			    int val1=stack.pop();
				int val2=stack.pop();
				int val3=val2-val1;
				stack.push(val3);
			
			}
		        break;
		}
		case "*":{
		    if(!stack.isEmpty()){
			
			
			    int val1=stack.pop();
				int val2=stack.pop();
				int val3=val1*val2;
				stack.push(val3);
			
			}
		        break;
		}
		case "/":{
		    if(!stack.isEmpty()){
			
			
			    int val1=stack.pop();
				int val2=stack.pop();
				int val3=val2/val1;
				stack.push(val3);
			
			}
		        break;
		}
		default:{
		       stack.push(Integer.parseInt(token));
			   break;
		}
	
	}

}

if(!stack.isEmpty()){

  return stack.pop();

}

return -1;
    }
}
