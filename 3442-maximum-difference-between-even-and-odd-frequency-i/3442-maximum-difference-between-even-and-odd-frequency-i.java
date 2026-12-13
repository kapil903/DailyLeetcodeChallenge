class Solution {
    public int maxDifference(String s) {
        int minEven = s.length();
        int maxOdd = 0;
       int[] hash = new int[26];
        for(char ch : s.toCharArray()){
            hash[ch - 'a']++;
        }
        for(int num : hash){
            if(num != 0){
                if(num % 2 == 0){
                    minEven = Math.min(num, minEven);
                }else{
                    maxOdd = Math.max(num, maxOdd);
                }
            }
            
        }
        return maxOdd - minEven;
    }
}