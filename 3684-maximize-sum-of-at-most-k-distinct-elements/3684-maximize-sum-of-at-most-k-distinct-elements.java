class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        for(int num : set){
            pq.offer(num);
            if(pq.size() > k){
                pq.poll();
            }
        }
        int n = Math.min(set.size(), k);
        int[] ans = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            ans[i] = pq.poll();
        }
        return ans;
    }
}