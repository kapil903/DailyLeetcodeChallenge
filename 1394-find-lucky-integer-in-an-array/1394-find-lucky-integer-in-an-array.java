class Solution {
    public int findLucky(int[] arr) {
        int[] hash = new int[501];
        int max = -1;
        for(int num : arr){
            hash[num]++;
        }
        for(int i = 1; i < 501; i++){
            int num = hash[i];
            if(num == i){
                max = Math.max(num, max);
            }
        }
        return max;
    }
}