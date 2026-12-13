class Solution {
    public int getLeastFrequentDigit(int n) {
        int[] hash = new int[10];
        while(n > 0){
            int digit = n % 10;
            hash[digit]++;
            n /= 10;
        }
        int minFreq= Integer.MAX_VALUE;
        int minDigit = 0;
        for(int i = 0; i < 10; i++){
            int num = hash[i];
            if(num != 0){
                if(num < minFreq){
                    minFreq = num;
                    minDigit = i;
                }
            }
        }
        return minDigit;
    }
}