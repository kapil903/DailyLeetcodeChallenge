class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int l = 0;
        int r = nums.length - 1;
        long product = 1;
        int cntNeg = 0;
        int cnt = 0;
        while(cnt < 2){
            if(Math.abs(nums[l]) > Math.abs(nums[r])){
                product *= nums[l];
                if(nums[l] < 0){
                    cntNeg++;
                }
                l++;
            }else{
                product *= nums[r];
                r--;
            }
            cnt++;
        }
        if(cntNeg == 0 || cntNeg == 2){
            product *= 100000;
        }
        else{
            product *= (-100000);
        }
        return product;
    }
}