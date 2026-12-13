class Solution {
    public int maxSubArray(int[] arr) {
        int currm = arr[0];
        int maxS = arr[0];

        for(int i = 1; i<arr.length; i++){
            currm = Math.max(arr[i] + currm, arr[i]);
            maxS = Math.max(maxS, currm);
        }
        return maxS;
    }
}