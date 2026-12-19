class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> mpp = new HashMap<>();
        for(String s : words){
            mpp.put(s, mpp.getOrDefault(s, 0)+1);
        }
        PriorityQueue<String> pq = new PriorityQueue<>(
            (a, b)->{
                if(mpp.get(a) == mpp.get(b)) return a.compareTo(b);
                return mpp.get(b) - mpp.get(a);
            }
        );
        for(String str : mpp.keySet()){
            pq.offer(str);
        }
        List<String> list = new ArrayList<>();
        for(int i = 0; i < k; i++){
            list.add(pq.poll());
        }
        return list;
    }
}