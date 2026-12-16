class Solution {
    public boolean isPossibleToSplit(int[] nums) {
        int[] hash = new int[101];
        for(int num : nums){
            hash[num]++;
        }
        for(int num : nums){
            if(hash[num] > 2){
                return false;
            }
        }
        return true;
    }
}