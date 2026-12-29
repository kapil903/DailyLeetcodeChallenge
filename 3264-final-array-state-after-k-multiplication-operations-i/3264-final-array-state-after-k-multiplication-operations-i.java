class Solution {
    int minIndex(int[] nums){
        int ind = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] < nums[ind]){
                ind = i;
            }
        }
        return ind;
    }
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        for(int i = 0; i < k; i++){
            int ind = minIndex(nums);
            nums[ind] *= multiplier;
        }
        return nums;
    }
}