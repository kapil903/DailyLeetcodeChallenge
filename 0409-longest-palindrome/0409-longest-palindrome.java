class Solution {
    public int longestPalindrome(String s) {
        int[] hash = new int[52];
        for(char ch : s.toCharArray()){
            int ind = 0;
            if (ch >= 'a' && ch <= 'z') {
                ind = ch - 'a';        
            }
            else if (ch >= 'A' && ch <= 'Z') {
                ind = ch - 'A' + 26;  
            }
            hash[ind]++;
        }
        int ans = 0;
        int maxOdd = 0;
        for(int num : hash){
            if(num > 0 && num % 2 == 0){
                ans += num;
            }else if(num > 0 && num % 2 != 0){
                if(num > maxOdd){
                    if(maxOdd > 0){
                        ans += maxOdd - 1;
                    }
                    maxOdd = num;
                }
                else{
                    ans += num - 1;
                }
            }
        }
        return ans + maxOdd;
    }
}