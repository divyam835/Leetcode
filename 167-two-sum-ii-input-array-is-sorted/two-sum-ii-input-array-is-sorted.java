class Solution {
    public int[] twoSum(int[] nums, int k) {
        int left = 0;
        int right = nums.length - 1;

        while(left < right){
            if((nums[left] + nums[right]) == k){
                int[] ans = {left + 1, right + 1};
                return ans;
            }

            else if((nums[left] + nums[right]) > k){
                right--;
            }
            else{
                left++;
            }
        }
        int[] ans2 = {-1, -1};
        return ans2;
    }
}