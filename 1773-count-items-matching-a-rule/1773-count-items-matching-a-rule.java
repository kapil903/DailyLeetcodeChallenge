class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int ind = 0;
        int cnt = 0;
        if(ruleKey.equals("type")){
            ind = 0;
        }else if(ruleKey.equals("color")){
            ind = 1;
        }else{
            ind = 2;
        }
        for(List<String> list : items){
            if(list.get(ind).equals(ruleValue)){
                cnt++;
            }
        }
        return cnt;
    }
}