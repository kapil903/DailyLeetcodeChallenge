class Solution {
    public int numberOfChild(int n, int k) {
        if(k <= n - 1){
            return k;
        }
        int m = n - 1;
        int q = k / m;
        if(q % 2 == 0){
            return k % m;
        }
        return m - (k % m);
    }
}