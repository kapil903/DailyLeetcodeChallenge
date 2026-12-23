class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[256];
        Arrays.fill(lastSeen, -1);
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            totalSum += (long) (i - lastSeen[ch]) * (n - i);
            lastSeen[ch] = i;
        }
        return totalSum;
    }
}