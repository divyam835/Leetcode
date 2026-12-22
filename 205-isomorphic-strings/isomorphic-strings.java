class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map <Character, Character> map = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }
        char arr1[] = s.toCharArray(); 
        char arr2[] = t.toCharArray();

        for(int i = 0; i<s.length(); i++){
            if(map.containsKey(arr1[i])){
                if (!map.get(arr1[i]).equals(arr2[i])){
                    return false;
                }
            }
            else{
                if(map.containsValue(arr2[i])){
                    return false;
                }
            }
            
            map.put(arr1[i], arr2[i]);
        }
        return true;
    }
}