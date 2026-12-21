class Solution {
    public int minOperations(int n) {
        int ans = 0;
        int num = 1;
        while(num < n){
            ans += (n - num);
            num += 2;
        }
        return ans;
    }
}