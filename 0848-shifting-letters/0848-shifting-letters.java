class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        StringBuilder sb = new StringBuilder();
        int sum = 0;
        for (int i = shifts.length - 1; i >= 0; i--) {
            sum = (sum + shifts[i]) % 26;
            char ch = (char)('a' + (s.charAt(i) - 'a' + sum) % 26);
            sb.append(ch);
        }
        return sb.reverse().toString();
    }
}