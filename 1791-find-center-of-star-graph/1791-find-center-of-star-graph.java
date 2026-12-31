class Solution {
    public int findCenter(int[][] edges) {
        for (int i = 0; i < 2; i++) {
            int num = edges[0][i];
            boolean present = true;
            for (int j = 1; j < edges.length; j++) {
                boolean found = false;
                for (int k = 0; k < 2; k++) {
                    if (num == edges[j][k]) {
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    present = false;
                    break;
                }
            }
            if (present) {
                return num;
            }
        }
        return -1;
    }
}