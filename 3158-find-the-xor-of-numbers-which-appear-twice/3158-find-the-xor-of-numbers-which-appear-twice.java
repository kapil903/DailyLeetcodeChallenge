class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        int[] hash = new int[51];
        int xor = 0;
        for(int num : nums){
            hash[num]++;
        }
        for(int i = 1; i < 51; i++){
            int num = hash[i];
            if(num == 2){
                xor ^= i;
            }
        }
        return xor;
    }
}