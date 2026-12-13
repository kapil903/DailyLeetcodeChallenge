class Solution {
    public int maxDifference(String s) {
        int minEven = s.length();
        int maxOdd = 0;
        Map<Character, Integer> mpp = new HashMap<>();
        for(char ch : s.toCharArray()){
            mpp.put(ch, mpp.getOrDefault(ch, 0) + 1);
        }
        for(char key : mpp.keySet()){
            int num = mpp.get(key);
            if(num % 2 == 0){
                minEven = Math.min(num, minEven);
            }else{
                maxOdd = Math.max(num, maxOdd);
            }
        }
        return maxOdd - minEven;
    }
}