class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] hash = new int[26];
        for(char ch : ransomNote.toCharArray()){
            hash[ch - 'a']++;
        }
        for(char ch : magazine.toCharArray()){
            if(hash[ch - 'a'] > 0){
                hash[ch- 'a']--;
            }
        }
        for(int num : hash){
            if(num > 0){
                return false;
            }
        }
        return true;
    }
}