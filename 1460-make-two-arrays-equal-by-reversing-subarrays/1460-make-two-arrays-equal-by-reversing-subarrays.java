class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
        int[] hash = new int[1001];
        for(int num : arr){
            hash[num]++;
        }
        for(int num : target){
            hash[num]--;
        }
        for(int num : hash){
            if(num != 0){
                return false;
            }
        }
        return true;
    }
}