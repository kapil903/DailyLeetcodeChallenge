class Solution {
    public int[] concatWithReverse(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2 * n];
        for(int i = n - 1; i >= 0; i--){
            ans[i] = nums[i];
            ans[2 * n - i - 1] = nums[i];
        }
        return ans;
    }
}