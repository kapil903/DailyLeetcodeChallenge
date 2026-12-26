class Solution {
    public int countCharacters(String[] words, String chars) {
        int sum = 0;
        int[] hash = new int[26];
        for (char ch : chars.toCharArray()) {
            hash[ch - 'a']++;
        }
        for (String str : words) {
            boolean flag = true;
            int[] h = hash.clone();
            for (char ch : str.toCharArray()) {
                if (h[ch - 'a'] <= 0) {
                    flag = false;
                    break;
                }
                h[ch - 'a']--;
            }
            if (flag) {
                sum += str.length();
            }
        }
        return sum;
    }
}