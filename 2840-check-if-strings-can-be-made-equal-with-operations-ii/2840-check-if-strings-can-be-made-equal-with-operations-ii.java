class Solution {
    public boolean checkStrings(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        int[] evenFreq = new int[26];
        int[] oddFreq = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            int c1 = s1.charAt(i) - 'a';
            int c2 = s2.charAt(i) - 'a';
            if (i % 2 == 0) {
                evenFreq[c1]++;
                evenFreq[c2]--;
            } else {
                oddFreq[c1]++;
                oddFreq[c2]--;
            }
        }
        for (int i = 0; i < 26; i++) {
            if (evenFreq[i] != 0 || oddFreq[i] != 0) {
                return false;
            }
        }
        return true;
    }
}