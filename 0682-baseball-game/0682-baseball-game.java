class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stk = new Stack<>();

        for(int i=0; i<operations.length; i++){
            if (!operations[i].equals("+") &&
                !operations[i].equals("D") &&
                !operations[i].equals("C")) {

                int sc = Integer.parseInt(operations[i]);
                stk.push(sc);
            }
            else if(operations[i].equals("+")){
                int prev = stk.pop();
                int newScore = stk.peek()+prev;

                stk.push(prev);
                stk.push(newScore);
                
            }
            else if(operations[i].equals("D")){
                int score = stk.peek() * 2;
                stk.push(score);
            }
            else if(operations[i].equals("C")){
                stk.pop();
            }
        }

        int sum=0; 

        while(!stk.isEmpty()){
            sum=sum+stk.pop();
            
        }
        return sum;
    }
}