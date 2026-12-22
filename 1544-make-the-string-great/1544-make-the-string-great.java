class Solution {
    public String makeGood(String s) {
        Stack<Character> st = new Stack<>();
        for(char ch : s.toCharArray()){
            if(st.isEmpty()){
                st.push(ch);
            }else if(Character.isUpperCase(ch) && st.peek() == Character.toLowerCase(ch)){
                st.pop();
            }else if(Character.isLowerCase(ch) && st.peek() == Character.toUpperCase(ch)){
                st.pop();
            }else{
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}