class Solution {
    public int minMoves(int[] nums) {
        int min = nums[0];
        for(int num : nums){
            if(num < min){
                min = num;
            }
        }
        int cnt = 0;
        for(int num : nums){
            cnt += num - min;
        }
        return cnt;
    }
}