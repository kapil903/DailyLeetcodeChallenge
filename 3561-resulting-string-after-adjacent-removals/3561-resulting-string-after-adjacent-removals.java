class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(char ch : s.toCharArray()){
            if(st.isEmpty()){
                st.push(ch);
                continue;
            }
            char top = st.peek();
            if((Math.abs(top - ch) == 1) || (top == 'a' && ch == 'z') || (top == 'z' && ch == 'a')) {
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