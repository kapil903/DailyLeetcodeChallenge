class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> mpp = new HashMap<>();
        for(String str : words){
            mpp.put(str, mpp.getOrDefault(str, 0) + 1);
        }
        List<Integer> list = new ArrayList<>();
        for(String str : mpp.keySet()){
            list.add(mpp.get(str));
        }
        Collections.sort(list, Collections.reverseOrder());
        List<String> keys = new ArrayList<>(mpp.keySet());
        Collections.sort(keys);
        Set<String> vis = new HashSet<>();
        List<String> ans = new ArrayList<>();
        for(int i = 0; i < k; i++){
            for(String s : keys){
                if(mpp.get(s) == list.get(i) && !vis.contains(s)){
                    ans.add(s);
                    vis.add(s);
                    break;
                }
            }
        }
        int start = 0;

        while(start < ans.size()){
            int end = start;
            List<String> temp = new ArrayList<>();
            while(end < ans.size() && mpp.get(ans.get(start)).equals(mpp.get(ans.get(end)))){
                temp.add(ans.get(end));
                end++;
            }
            Collections.sort(temp);
            for(int i = 0; i < temp.size(); i++){
                ans.set(start + i, temp.get(i));
            }
            start = end;
        }
        return ans;
    }
}