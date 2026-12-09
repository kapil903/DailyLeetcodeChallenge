class Solution {
    public int waysToSplitArray(int[] nums) {
        long sum = 0;
        for(int num : nums){
            sum += num;
        }
        int n = nums.length;
        int cnt = 0;
        long lSum = 0;
        long rSum = 0;
        for(int i = 0; i < n - 1; i++){
            lSum += nums[i];
            rSum = sum - lSum;
            if(lSum >= rSum){
                cnt++;
            }
        }
        return cnt;
    }
}