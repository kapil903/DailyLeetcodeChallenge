class Solution {
    public int minBitFlips(int start, int goal) {
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        while(start > 0){
            sb1.append(start % 2);
            start /= 2;
        }
        while(goal > 0){
            sb2.append(goal % 2);
            goal /= 2;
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