class Solution {
    public double trimMean(int[] arr) {
        Arrays.sort(arr);
        int small = (int) (arr.length * 0.05);
        int large = (int) (arr.length * 0.05);
        int sum = 0;
        int cnt = 0;
        for (int i = small; i < arr.length - large; i++) {
            sum += arr[i];
            cnt++;
        }
        return (double) sum / cnt;
    }
}