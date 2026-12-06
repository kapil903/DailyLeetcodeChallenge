class Solution {
    int digitSum(int num){
        int sum = 0;
        while(num > 0){
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
    public int minElement(int[] nums) {
        int min = 40;
        for(int num : nums){
            int sum = digitSum(num);
            if(sum < min){
                min = sum;
            }
        }
        return min;
    }
}