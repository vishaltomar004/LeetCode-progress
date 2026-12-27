class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {

     int row = grid.length;
     int col = grid[0].length;

     if(grid[0][0] == 1 || grid[row-1][col-1]==1){
        return -1;
     }

     int dr[] = {-1,-1,-1,0,0,1,1,1};
     int dc[] ={-1,0,1,-1,1,-1,0,1};

     Queue<int[]> q = new LinkedList<>();
     boolean visited[][] = new boolean[row][col];
     
     q.offer(new int[] {0,0,1});
     visited[0][0] = true;

     while(!q.isEmpty()){

        int pair [] = q.poll();
        int x = pair[0];
        int y =pair[1];
        int dist = pair[2];

        if(x == row-1 && y == col-1){
            return dist;
        }

        for(int i =0 ; i< 8 ;i++){
            int newR = x + dr[i];
            int newC = y + dc[i];

            if(newR >= 0 && newR < row && newC >= 0 && newC < col && grid[newR][newC] != 1 && !visited[newR][newC]){
                visited[newR][newC] = true;
                q.offer(new int[]{newR , newC , dist+1});
            }
        }
     }

     return -1;

    }
}