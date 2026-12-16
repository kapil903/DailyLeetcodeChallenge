class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        if (n > m) return false;
        int[] hash1 = new int[26];
        for (char ch : s1.toCharArray()) {
            hash1[ch - 'a']++;
        }
        int[] hash2 = new int[26];
        for (int i = 0; i < n; i++) {
            char ch = s2.charAt(i);
            hash2[ch - 'a']++;
        }
        int curr = n;
        int last = 0;
        while (true) {
            boolean ans = true;
            for (char ch : s1.toCharArray()) {
                if (hash2[ch - 'a'] != hash1[ch - 'a']) {
                    ans = false;
                    break;
                }
            }
            if (ans) return true;
            if (curr == m) break;
            hash2[s2.charAt(curr) - 'a']++;
            hash2[s2.charAt(last) - 'a']--;
            curr++;
            last++;
        }
        return false;
    }
}