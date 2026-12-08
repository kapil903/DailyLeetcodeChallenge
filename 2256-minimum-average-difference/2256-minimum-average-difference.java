class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        for(int num : nums){
            sum += num;
        }
        int n = nums.length;
        long lSum = 0;
        long min = Integer.MAX_VALUE;
        int ans = 0;
        for(int i = 0; i < n; i++){
            lSum += nums[i];
            long rSum = sum - lSum;
            long lAvg = lSum / (i + 1);
            long rAvg = 0;
            if(n - i - 1 != 0){
                rAvg = rSum / (n - i - 1);
            } 
            long diff = Math.abs(lAvg - rAvg);
            if(diff < min){
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}