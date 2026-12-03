class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for(String s: tokens){
            if(s.equals("+")){
                int secondnum = stack.pop();
                int firstnum = stack.pop();
                int num =  firstnum + secondnum;
                stack.push(num);

            }
            else if(s.equals("*")){
                int secondnum = stack.pop();
                int firstnum = stack.pop();
                int num =  firstnum * secondnum;
                stack.push(num);
            }
            else if(s.equals("-")){
                int secondnum = stack.pop();
                int firstnum = stack.pop();
                int num =  firstnum - secondnum;
                stack.push(num);
            }
            else if(s.equals("/")){
                int secondnum = stack.pop();
                int firstnum = stack.pop();
                int num =  firstnum / secondnum;
                stack.push(num);
            }
            else{
                stack.push(Integer.parseInt(s));
            }
        }
        return stack.pop();
    }
}
