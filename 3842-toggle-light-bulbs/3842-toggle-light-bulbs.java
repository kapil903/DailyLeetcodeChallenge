class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] hash = new int[101];
        for(int num : bulbs){
            hash[num]++;
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i < 101; i++){
            int num = hash[i];
            if(num % 2 != 0){
                ans.add(i);
            }
        }
        return ans;
    }
}