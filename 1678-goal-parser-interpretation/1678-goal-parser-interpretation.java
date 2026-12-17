class Solution {
    public String interpret(String command) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int n = command.length();
        while(i < n){
            char ch = command.charAt(i);
            if(ch == 'G'){
                sb.append(ch);
                i++;
            }
            else if(ch == '('){
                if(i + 1 < n && command.charAt(i + 1) == ')'){
                    sb.append('o');
                    i += 2;
                }else if(i + 1 < n && command.charAt(i + 1) == 'a'){
                    sb.append("al");
                    i += 4;
                }
            }
        }
        return sb.toString();
    }
}