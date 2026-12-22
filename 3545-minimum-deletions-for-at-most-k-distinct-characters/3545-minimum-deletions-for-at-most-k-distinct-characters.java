class Solution {
    public int minDeletion(String s, int k) {
        int[] hash = new int[26];
        for(char ch : s.toCharArray()){
            hash[ch - 'a']++;
        }
        int cnt = 0;
        Arrays.sort(hash);
        for(int i = 26 - k - 1; i >= 0; i--){
            cnt += hash[i];
        }
        return cnt;
    }
}