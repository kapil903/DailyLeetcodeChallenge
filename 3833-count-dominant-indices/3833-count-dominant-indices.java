class Solution {
    public int dominantIndices(int[] nums) {
        int sum = 0;
        for(int num : nums){
            sum += num;
        }
        int rem = nums.length;
        int cnt = 0;
        for(int i = 0; i < nums.length - 1; i++){
            rem--;
            sum -= nums[i];
            double avg = (sum / rem);
            if(nums[i] > avg){
                cnt++;
            }
        }
        return cnt;
    }
}