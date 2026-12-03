class Solution {
    public int minOperations(int[] nums) {
        int max = nums[0];
        int minOp = 0;
        for(int i = 1; i < nums.length; i++){
            if(max >= nums[i]){
                minOp += max - nums[i] + 1;
                max++;
            }else{
                max = nums[i];
            }
        }
        return minOp;
    }
}