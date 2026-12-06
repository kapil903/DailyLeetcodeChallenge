class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int[] ans = new int[2];
        int ind = 0;
        int[] hash = new int[nums.length];
        for(int num : nums){
            if(hash[num] != 0){
                ans[ind++] = num;
            }
            else{
                hash[num]++;
            }
        }
        return ans;
    }
}