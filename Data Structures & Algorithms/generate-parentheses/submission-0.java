class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        Stack<Character> stack = new Stack<>();
        backtrack(result,stack,0,0,n);
        return result;

    }
    public void backtrack(List<String> result,Stack<Character> stack, int open,int close,int max){
         StringBuilder sb = new StringBuilder();
        if(stack.size()==2*max){
         for(Character ch:stack){
            sb.append(ch);
         }
	      result.add(sb.toString());
          return;
      }
 if(open<max){
      stack.push('(');
      backtrack(result,stack,open+1,close,max);
      stack.pop();
 }
 if(close<open){
      stack.push(')');
	  backtrack(result,stack,open,close+1,max);
      stack.pop();
 }
    }
}
