class Solution {
    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> mpp = new HashMap<>();
        for(int num : nums){
            mpp.put(num, mpp.getOrDefault(num , 0) + 1);
        }
        int max = 0;
        for(int num : mpp.values()){
            if(num > max){
                max = num;
            }
        }
        int min = nums.length;
        for(int key : mpp.keySet()){
            if(mpp.get(key) == max){
                int start = -1;
                int end = -1;
                for(int i = 0; i < nums.length; i++){
                    if(nums[i] == key){
                        if(start == -1){
                            start = i;
                        }
                        end = i;
                    }
                }
                min = Math.min(min, end - start + 1);
            }
        }
        return min;
    }
}