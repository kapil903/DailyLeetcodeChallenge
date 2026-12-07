class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int total = 0;
        for(int num : arr){
            total += num;
        }
        if(total % 3 != 0) return false;
        int target = total / 3;
        int sum = 0;
        int cnt = 0;
        for(int i = 0; i < arr.length - 1; i++){
            sum += arr[i];
            if(sum == target){
                cnt++;
                sum = 0;
            }
            if(cnt == 2){
                return true;
            }
        }
        return false;
    }
}