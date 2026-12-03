class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        ArrayList<String> list1 = new ArrayList<>(Arrays.asList(s1.split(" ")));
        ArrayList<String> list2 = new ArrayList<>(Arrays.asList(s2.split(" ")));
        ArrayList<String> ans = new ArrayList<>();
        HashMap<String, Integer> mpp = new HashMap<>();
        for(String str : list1){
            mpp.put(str, mpp.getOrDefault(str, 0) + 1);
        }
        for(String str : list2){
            mpp.put(str, mpp.getOrDefault(str, 0) + 1);
        }
        for(String str : mpp.keySet()){
            if(mpp.get(str) == 1){
                ans.add(str);
            }
        }
        String[] pro = new String[ans.size()];
        for(int i = 0; i < ans.size(); i++){
            pro[i] = ans.get(i);
        }
        return pro;
    }
}