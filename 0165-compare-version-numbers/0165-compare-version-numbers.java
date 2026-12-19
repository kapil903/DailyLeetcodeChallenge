class Solution {
    public int compareVersion(String version1, String version2) {
        int i = 0;
        int j = 0;
        int n = version1.length();
        int m = version2.length();
        while(i < n || j < m){
            int num1 = 0;
            int num2 = 0;
            while(i < n && version1.charAt(i) != '.'){
                char ch = version1.charAt(i);
                num1 = num1 * 10 + (ch - '0');
                i++;
            }
            while(j < m && version2.charAt(j) != '.'){
                char ch = version2.charAt(j);
                num2 = num2 * 10 + (ch - '0');
                j++;
            }
            if(num1 > num2){
                return 1;
            }
            else if(num1 < num2){
                return -1;
            }
            i++;
            j++;
        }
        return 0;
    }
}