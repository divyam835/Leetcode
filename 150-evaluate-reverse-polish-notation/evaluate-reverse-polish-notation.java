class Solution {
    public int evalRPN(String[] tokens) {
        Deque <Integer> stack = new ArrayDeque<>();
        for(int i = 0; i<tokens.length; i++){
            if(tokens[i].equals("+") || tokens[i].equals("-") || tokens[i].equals("*") || tokens[i].equals("/")){
                if(tokens[i].equals("+")){
                    int a = stack.pop();
                    int b = stack.pop();
                    stack.push(a+b);
                }
                else if(tokens[i].equals("-")){
                    int a = stack.pop();
                    int b = stack.pop();
                    stack.push(b-a);
                }
                else if(tokens[i].equals("*")){
                    int a = stack.pop();
                    int b = stack.pop();
                    stack.push(a*b);
                }
                else if(tokens[i].equals("/")){
                    int a = stack.pop();
                    int b = stack.pop();
                    stack.push(b/a);
                }
            }
            else{
                int num = Integer.parseInt(tokens[i]);
                stack.push(num);
            }
        }
        return stack.peek();
    }
}