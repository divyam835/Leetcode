class Solution {
    public boolean isAnagram(String s, String t) {
        Map <Character, Integer> maps = new HashMap<>();
        Map <Character, Integer> mapt = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }

        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();

        for(int i = 0; i<arr1.length; i++){
            int count = 0;

            if(maps.containsKey(arr1[i])){
                maps.put(arr1[i], maps.get(arr1[i]) + 1);
            }
            else{
                maps.put(arr1[i], 1);
            }

            if(mapt.containsKey(arr2[i])){
                mapt.put(arr2[i], mapt.get(arr2[i]) + 1);
            }
            else{
                mapt.put(arr2[i], 1);
            }
        }
        return maps.equals(mapt);
    }
}