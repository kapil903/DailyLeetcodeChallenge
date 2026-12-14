class Solution {
    public int hammingDistance(int x, int y) {
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        while(x > 0){
            sb1.append(x % 2);
            x /= 2;
        }
        while(y > 0){
            sb2.append(y % 2);
            y /= 2;
        }
        int i = 0;
        int j = 0;
        int min = 0;
        while(i < sb1.length() && j < sb2.length()){
            if(sb1.charAt(i) != sb2.charAt(j)){
                min++;
            }
            i++;
            j++;
        }
        while(i < sb1.length()){
            if(sb1.charAt(i) != '0') min++;
            i++;
        }
        while(j < sb2.length()){
            if(sb2.charAt(j) != '0') min++; 
            j++;
        }
        return min;
    }
}