class Solution {
    public boolean wordPattern(String pattern, String s) {
        int n1 = pattern.length();

        s = s.trim();
        String[] arr = s.split(" ");
        int n2 = arr.length;

        if(n1 != n2){
            return false;
        }

        HashMap <Character, String> map = new HashMap<>();
        HashSet<String> set = new HashSet<>();

        for(int i = 0; i<n1; i++){
            if(map.containsKey(pattern.charAt(i))){
                if(!map.get(pattern.charAt(i)).equals(arr[i])){
                    return false;
                }
            }
            else{
                map.put(pattern.charAt(i), arr[i]);
                if(set.contains(arr[i])){
                    return false;
                }
                set.add(arr[i]);
            }
        }
        return true;
    }
}