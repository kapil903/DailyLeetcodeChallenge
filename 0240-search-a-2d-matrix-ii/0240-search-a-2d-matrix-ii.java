
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int left = 0;
        int right = matrix[0].length - 1;
        int min = -1;
        while(left <= right) {
            int mid = (left + right) / 2;
            if(target == matrix[0][mid]) {
                return true;
            }
            else if(target < matrix[0][mid]) {
                right = mid - 1;
            }
            else {
                min = mid;
                left = mid + 1;
            }
        }
        for(int i = 0; i <= min; i++) {
            int l = 0;
            int r = matrix.length - 1;
            while(l <= r) {
                int mid = (l + r) / 2;
                if(target == matrix[mid][i]) {
                    return true;
                }
                else if(target > matrix[mid][i]) {
                    l = mid + 1;
                }
                else {
                    r = mid - 1;
                }
            }
        }
        return false;
    }
}
