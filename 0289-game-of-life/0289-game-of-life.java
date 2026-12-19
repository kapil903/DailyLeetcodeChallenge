class Solution {
    public void gameOfLife(int[][] board) {
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1,  0,  1, -1, 1, -1, 0, 1};
        int n = board.length;
        int m = board[0].length;
         int[][] next = new int[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                int live = 0;
                int dead = 0;
                for (int k = 0; k < 8; k++) {
                    int nr = i + dx[k];
                    int nc = j + dy[k];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < m) {
                        if(board[nr][nc] == 0){
                            dead++;
                        }else{
                            live++;
                        }
                    }
                }
                if(board[i][j] == 0){
                    if(live == 3){
                        next[i][j] = 1;
                    }
                }else{
                    if(live == 2 || live == 3){
                        next[i][j] = 1;
                    }
                }
            }
        }
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                board[i][j] = next[i][j];
            }
        }
    }
}