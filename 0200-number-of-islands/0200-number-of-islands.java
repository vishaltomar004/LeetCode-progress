class Solution {
    public int numIslands(char[][] grid) {

      int row = grid.length;
      int col = grid[0].length;
        int xdr[] = {-1,0,1,0};
            int ydr[] = {0,1,0,-1};

        int visited[][] = new int[row][col];
       int island =0;
        for(int i =0; i<row ; i++){
            for(int j =0 ; j<col; j++){
                if(visited[i][j] !=1 && grid[i][j] == '1') {
                    bfs(grid , visited , i , j, xdr , ydr);
                    island++;
                }
            }
        }
return island;        
    }
void bfs(char grid[][] , int visited[][] , int x, int y, int xdr[] , int ydr[]){

    visited[x][y] = 1;

    for(int i =0 ; i<4 ; i++){
        int newR = x + xdr[i];
        int newY = y +ydr[i];

        if(newR >=0 && newR < grid.length && newY >=0 && newY < grid[0].length && grid[newR][newY] == '1' && visited[newR][newY] != 1){
            bfs(grid , visited ,  newR, newY , xdr , ydr);
        }
    }
}

}