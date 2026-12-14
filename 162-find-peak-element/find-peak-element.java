class Solution {
    public int findPeakElement(int[] nums) {
        int s = 0;
        int l = nums.length - 1;

        while(s < l){
            int mid = s + (l-s)/2;

            if(nums[mid] < nums[mid + 1]){
                s = mid + 1;
            }
            else{
                l = mid;
            }
        }
        return l;
    }
}