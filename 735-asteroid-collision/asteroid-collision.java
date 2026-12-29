class Solution {
    public int[] asteroidCollision(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>();

        for(int ast : nums){
            boolean alive = true;
            while(alive && !stack.isEmpty() && stack.peek() > 0 && ast < 0){
                int incomming = -1 * ast;
                int peek = stack.peek();
                if(peek < incomming){
                    stack.pop();
                }
                else if(peek == incomming){
                    stack.pop();
                    alive = false;
                }
                else{
                    alive = false;
                }
            }
            if(alive){
                stack.push(ast);
            }
        }

        int[] ans = new int[stack.size()];
        for(int i = stack.size() - 1; i>=0; i--){
            ans[i] = stack.pop();
        }
        return ans;
    }
}