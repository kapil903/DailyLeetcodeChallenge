class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int min = Integer.MAX_VALUE;
        for(int i = l; i <= r; i++){
            int sum = 0;
            for(int j = 0; j < i; j++){
                sum += nums.get(j);
            }
            if(sum > 0){
                min = Math.min(min, sum);
            }
            int prev = 0;
            int curr = i;
            while(curr < nums.size()){
                sum -= nums.get(prev);
                sum += nums.get(curr);
                if(sum > 0){
                    min = Math.min(min, sum);
                }
                curr++;
                prev++;
            }
        }
        if(min == Integer.MAX_VALUE) return -1;
        return min;
    }
}