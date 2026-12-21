class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        int low = 0;
        int high = n - 1;
        int firInd = n;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (intervals[mid][1] >= newInterval[0]) {
                firInd = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        low = 0;
        high = n - 1;
        int secInd = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (intervals[mid][0] <= newInterval[1]) {
                secInd = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        if (firInd > secInd) {
            int[][] result = new int[n + 1][2];
            int idx = 0;
            for (int i = 0; i < firInd; i++) {
                result[idx++] = intervals[i];
            }
            result[idx++] = newInterval;
            for (int i = firInd; i < n; i++) {
                result[idx++] = intervals[i];
            }
            return result;
        }
        int start = Math.min(newInterval[0], intervals[firInd][0]);
        int end = Math.max(newInterval[1], intervals[secInd][1]);
        int[][] result = new int[n - (secInd - firInd)][2];
        int idx = 0;
        for (int i = 0; i < firInd; i++) {
            result[idx++] = intervals[i];
        }
        result[idx][0] = start;
        result[idx][1] = end;
        idx++;
        for (int i = secInd + 1; i < n; i++) {
            result[idx++] = intervals[i];
        }
        return result;
    }
}