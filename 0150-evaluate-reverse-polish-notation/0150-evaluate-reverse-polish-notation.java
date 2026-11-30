class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stk = new Stack<>();

        for(int i=0; i<tokens.length; i++){
            if(tokens[i].equals("+")){
                int prev1 = stk.pop();
                int prev2 = stk.pop();
                stk.push(prev1+prev2);
                    }
            else if(tokens[i].equals("-")){
                int prev1 = stk.pop();
                int prev2 = stk.pop();
                stk.push(prev2-prev1);
                    }
            else if(tokens[i].equals("*")){
                int prev1 = stk.pop();
                int prev2 = stk.pop();
                stk.push(prev1*prev2);
                    }
            else if(tokens[i].equals("/")){
                int prev1 = stk.pop();
                int prev2 = stk.pop();
                stk.push(prev2/prev1);
                    }
            else{
                stk.push(Integer.parseInt(tokens[i]));
            }
        }
        return stk.pop();
    }
}