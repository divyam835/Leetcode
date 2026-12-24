class Solution {
    public int firstUniqChar(String s) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        Set<Character> seen = new HashSet<>();

        for(int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(!seen.contains(c)) {
                seen.add(c);
                map.put(c, i);
            } 
            else{
                map.remove(c);
            }
        }

        if(!map.isEmpty()) {
            return map.values().iterator().next();
        }
        return -1;
    }
}
