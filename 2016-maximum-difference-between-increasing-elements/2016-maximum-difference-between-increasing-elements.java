class Solution {
    public int maximumDifference(int[] nums) {
        int min = Integer.MAX_VALUE;
        int maxProfit = -1;
        for(int num : nums){
            min = Math.min(num, min);
            int diff = num - min;
            maxProfit = Math.max(maxProfit, diff);
        }
        if(maxProfit == 0){
            return -1;
        }
        return maxProfit;
    }
}