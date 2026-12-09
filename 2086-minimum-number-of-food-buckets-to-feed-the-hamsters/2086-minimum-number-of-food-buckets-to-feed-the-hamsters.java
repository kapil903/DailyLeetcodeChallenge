class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int cnt = 0;
        boolean[] hash = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (i + 2 < n && hamsters.substring(i, i + 3).equals("HHH")) {
                return -1;
            }
        }
        for (int i = 1; i < n - 1; i++) {
            if (hamsters.charAt(i) == '.' &&
                hamsters.charAt(i - 1) == 'H' &&
                hamsters.charAt(i + 1) == 'H') {
                cnt++;
                hash[i - 1] = true;
                hash[i + 1] = true;
                i += 2;
            }
        }
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H' && !hash[i]) {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    cnt++;
                    hash[i] = true;
                    hash[i + 1] = true;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    cnt++;
                    hash[i] = true;
                    hash[i - 1] = true;
                } else {
                    return -1;
                }
            }
        }
        return cnt;
    }
}