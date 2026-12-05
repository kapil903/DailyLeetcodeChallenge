class Solution {
    public int repeatedNTimes(int[] nums) {
        int[] hash = new int[10001];
        for(int num : nums){
            if(hash[num] != 0){
                return num;
            }
            hash[num]++;
        }
        return -1;
    }
}