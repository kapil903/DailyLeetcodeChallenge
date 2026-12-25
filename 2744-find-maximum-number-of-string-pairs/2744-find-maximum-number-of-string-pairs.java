class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        int n = words.length;
        int[] vis = new int[n];
        int cnt = 0;
        for(int i = 0; i < n; i++){
            for(int j = i + 1; j < n; j++){
                if(vis[i] == 0 && vis[j] == 0){
                    if(words[i].charAt(0) == words[j].charAt(1) && words[i].charAt(1) == words[j].charAt(0)){
                        cnt++;
                        vis[i] = 1;
                        vis[j] = 1;
                    }
                }
            }
        }
        return cnt;
    }
}