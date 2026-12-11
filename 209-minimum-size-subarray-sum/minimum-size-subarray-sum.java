class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int left = 0;
        int best = Integer.MAX_VALUE;
        int sum = 0;

        for(int right = 0; right < n; right++){
            sum += nums[right];

            while(sum>=target){
                best = Math.min(best, (right - left + 1));
                sum = sum - nums[left];
                left++;
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }
}