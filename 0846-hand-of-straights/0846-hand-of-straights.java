class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : hand) {
            pq.add(num);
        }
        while (!pq.isEmpty()) {
            int num = pq.poll();
            for(int i = 0; i < groupSize - 1; i++){
                num = num + 1;
                if(!pq.contains(num)){
                    return false;
                }
                else{
                    pq.remove(num);
                }
            }
        }
        return true;
    }
}