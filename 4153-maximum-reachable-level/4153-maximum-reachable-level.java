class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int time = 0;
        while(x < 100){
            int rate;
            if(x >= 70){
                rate = slowRate;
            }else{
                rate = fastRate;
            }
            if(time + rate > t){
                break;
            }
            x++;
            time += rate;
        }
        return x;
    }
}