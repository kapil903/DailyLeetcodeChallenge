class Solution {
    public int pivotInteger(int n) {
        int left = 1;
        int right = n;
        int leftSum = left;
        int rightSum = right;
        while (left < right) {
            if (leftSum < rightSum) {
                left++;
                leftSum += left;
            } 
            else if (leftSum > rightSum) {
                right--;
                rightSum += right;
            } 
            else {
                left++;
                leftSum += left;
                right--;
                rightSum += right;
            }
        }
        if(leftSum == rightSum) return left;
        return -1;
    }
}