class Solution {
    public int removeDuplicates(int[] nums){
        if (nums.length == 0) return 0;
        int dup = 0;
        for(int i = 1; i<nums.length; i++){
            if(nums[dup] != nums[i]){
                dup++;
                nums[dup] = nums[i];
            }
        }
        return dup+1;
    }
}