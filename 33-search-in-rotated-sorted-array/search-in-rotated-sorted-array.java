class Solution {
    public int search(int[] nums, int t) {
        int s = 0;
        int l = nums.length - 1;

        while (s <= l) {
            int mid = s + (l - s) / 2;

            if (nums[mid] == t) {
                return mid;
            }

            if (nums[s] <= nums[mid]) {
                if (nums[s] <= t && t < nums[mid]) {
                    l = mid - 1;
                } else {
                    s = mid + 1;
                }
            } 
            
            else {
                if (nums[mid] < t && t <= nums[l]) {
                    s = mid + 1;
                } else {
                    l = mid - 1;
                }
            }
        }
        return -1;
    }
}
