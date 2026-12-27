class Solution {
    public String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();

        for(String part : path.split("/")){
            if(part.equals("") || part.equals(".")){
                continue;
            } 
            else if(part.equals("..")){
                if(!stack.isEmpty()){
                    stack.removeLast();
                }
            } 
            else{
                stack.addLast(part);
            }
        }

        return "/" + String.join("/", stack);
    }
}