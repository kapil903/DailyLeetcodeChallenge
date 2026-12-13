class Solution {
    public int maximizeExpressionOfThree(int[] nums) {
        int max = Integer.MIN_VALUE;
        int secMax = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int num : nums){
            if(num > max){
                secMax = max;
                max = num;
            }else if(num > secMax){
                secMax = num;
            }
            min = Math.min(num, min);
        }
        return max + secMax - min;
    }
}