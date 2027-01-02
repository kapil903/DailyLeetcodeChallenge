
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Set<List<Integer>> result = new HashSet<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                Set<Long> set = new HashSet<>();
                for (int k = j + 1; k < n; k++) {
                    long rem = (long) target - nums[i] - nums[j] - nums[k];
                    if (set.contains(rem)) {
                        List<Integer> list = Arrays.asList(nums[i], nums[j], nums[k],(int) rem);
                        Collections.sort(list);
                        result.add(list);
                    }
                    set.add((long) nums[k]);
                }
            }
        }
        return new ArrayList<>(result);
    }
}
