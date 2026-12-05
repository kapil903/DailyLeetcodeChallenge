class Solution {
    public boolean isPossibleDivide(int[] nums, int k) {
        if (nums.length % k != 0) {
            return false;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int num : nums) {
            pq.add(num);
        }
        while (!pq.isEmpty()) {
            int num = pq.poll();
            for(int i = 0; i < k - 1; i++){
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