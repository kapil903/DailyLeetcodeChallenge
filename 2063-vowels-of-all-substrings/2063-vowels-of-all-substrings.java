class Solution {
    public long countVowels(String word) {
        int n = word.length();
        long ans = 0;
        for(int i = 0; i < n ; i++){
            char ch = word.charAt(i);
            if(ch == 'a' || ch == 'i' || ch == 'e' || ch == 'o' || ch == 'u'){
                ans += (long)(i + 1) * (n - i);
            }
        }
        return ans;
    }
}