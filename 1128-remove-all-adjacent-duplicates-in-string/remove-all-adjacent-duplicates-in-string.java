class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for(int i = 0; i<s.length(); i++){
            if(!stack.isEmpty()){
                char peek = stack.peek();
                if(s.charAt(i) == peek){
                    stack.pop();
                }
                else{
                    stack.push(s.charAt(i));
                }
            }
            else{
                stack.push(s.charAt(i));
            }
        }
        int size = stack.size();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<size; i++){
            sb.append(stack.pop());
        }
        sb.reverse();
        String ans = sb.toString();
        return ans;
    }
}