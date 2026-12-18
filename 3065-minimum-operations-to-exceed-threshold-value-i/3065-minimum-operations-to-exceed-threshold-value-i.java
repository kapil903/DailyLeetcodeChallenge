class Solution {
    public int minOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int cnt = 0;
        for(int num : nums){
            if(num < k){
                cnt++;
            }else{
                break;
            }
        }
        return cnt;
    }
}