class Solution {
    public int firstUniqueEven(int[] nums) {
        int[] hash = new int[101];
        for(int num : nums){
            hash[num]++;
        }
        for(int num : nums){
            if(num % 2 == 0 && hash[num] == 1){
                return num;
            }
        }
        return -1;

    }
}