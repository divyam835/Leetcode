class Solution {
    public int calPoints(String[] ops) {
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i<ops.length; i++){
            if(ops[i].equals("C")){
                stack.pop();
            }
            else if(ops[i].equals("D")){
                stack.push(2 * (int)(stack.peek()));
            }
            else if(ops[i].equals("+")){
                int a = (int)stack.pop();
                int b = (int)stack.pop();
                int c = a + b;

                stack.push(b);
                stack.push(a);
                stack.push(c);
            }
            else{
                stack.push(Integer.parseInt(ops[i]));
            }
        }
        int sum = 0;
        while(!stack.isEmpty()){
            sum += stack.pop();
        }
        return sum;
    }
}