class Solution {
    public int longestConsecutive(int[] nums) {
        int output = 0;
        HashSet<Integer> set = new HashSet<>();

        for(int i = 0; i<nums.length; i++){
            set.add(nums[i]);
        }

        for(int num : set){
            if(!set.contains(num + 1)){   
                int a = 1;
                while(set.contains(num - a)){
                    a++;
                }
                if(output < a){
                    output = a;
                }
            }
        }
        return output;
    }
}