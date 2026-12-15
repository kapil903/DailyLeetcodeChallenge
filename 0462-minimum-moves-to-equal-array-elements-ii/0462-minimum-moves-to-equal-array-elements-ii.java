import java.util.Arrays;
class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int mid = nums[nums.length / 2];
        int cnt = 0;
        for (int num : nums) {
            cnt += Math.abs(num - mid);
        }
        return cnt;
    }
}