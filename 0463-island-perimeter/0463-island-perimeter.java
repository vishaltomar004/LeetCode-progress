class Solution {
    public int islandPerimeter(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        int ans = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (grid[i][j] == 1) {
                    for (int k = 0; k < 4; k++) {
                        int newR = i + dr[k];
                        int newC = j + dc[k];
                        if (newR < 0 || newR >= row || newC < 0 || newC >= col || grid[newR][newC] == 0) {
                            ans++;
                        }
                    }
                }
            }
        }
        return ans;
    }
}
