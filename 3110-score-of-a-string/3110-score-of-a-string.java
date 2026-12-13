class Solution {
    public int scoreOfString(String s) {
        char prev = s.charAt(0);
        int sum = 0;
        for(int i = 1; i < s.length(); i++){
            char curr = s.charAt(i);
            int num1 = (int)prev;
            int num2 = (int)curr;
            prev = curr;
            sum += Math.abs(num1- num2);
        }
        return sum;
    }
}