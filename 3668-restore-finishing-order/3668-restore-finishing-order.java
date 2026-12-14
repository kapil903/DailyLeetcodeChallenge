class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        int[] hash = new int[order.length + 1];
        int[] ans = new int[friends.length];
        for(int num : friends){
            hash[num]++;
        }
        int i = 0;
        for(int num : order){
            if(hash[num] != 0){
                ans[i++] = num;
            }
        }
        return ans;
    }
}