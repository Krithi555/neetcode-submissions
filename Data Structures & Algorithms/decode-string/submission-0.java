class Solution {
    public String decodeString(String s) {
        int k=0;
        StringBuilder current = new StringBuilder();
        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                k = k*10 + (ch-'0');
            }
            else if(ch=='['){
                countStack.push(k);
                stringStack.push(current);
                current = new StringBuilder();
                k=0;
            }
            else if(ch==']'){
                StringBuilder decodedString = stringStack.pop();
                int c=countStack.pop();
                for(int i=0;i<c;i++){
                    decodedString.append(current);
                }
                current=decodedString;
            }
            else{
                current.append(ch);
            }
        }
        return current.toString();
    }
}